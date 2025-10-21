package com.academix.lms.service.impl;

import java.time.DayOfWeek;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ClassAlreadyExistException;
import com.academix.lms.exception.ClassBeingReferencedException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddClassForm;
import com.academix.lms.model.dto.admin.output.AddAcademicYearMetadata;
import com.academix.lms.model.dto.admin.output.SchoolClassInfoDto;
import com.academix.lms.model.dto.admin.output.SchoolClassListDto;
import com.academix.lms.model.dto.admin.output.StudentRegisterClassMetadataDto;
import com.academix.lms.model.dto.student.output.StudentClassDetailsDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassListDto;
import com.academix.lms.model.entity.SchoolClass;
import com.academix.lms.model.entity.Timetable;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TimetablePeriodRepository;
import com.academix.lms.model.repo.TimetableRepository;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.AcademicYearService;
import com.academix.lms.service.CurriculumService;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.ExamService;
import com.academix.lms.service.GradeService;
import com.academix.lms.service.SchoolClassService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SchoolClassServiceImpl implements SchoolClassService {

	private final SchoolClassRepository classRepo;
	private final AcademicYearService academicYearService;
	private final CurriculumService curriculumService;
	private final GradeService gradeService;
	private final EnrollmentService enrollmentService;
	private final ExamService examService;
	private final TimetableRepository timetableRepo;
	private final SubjectRepository subjectRepo;
	private final TimetablePeriodRepository periodRepo;

	@Override
	@Transactional
	public void addClass(AddClassForm form) {
		var schoolClass = new SchoolClass();
		var academicYear = academicYearService.findById(form.getAcademicYearId());
		var grade = gradeService.findGradeById(form.getGradeId());
		var curriculum = curriculumService.findById(form.getCurriculumId());
		// Set Academic Year
		schoolClass.setAcademicYear(academicYear);
		// Set grade
		schoolClass.setGrade(grade);
		// Set Curriculum
		schoolClass.setCurriculum(curriculum);
		// Set Name and Status
		schoolClass.setName(form.getName());
		schoolClass.setCurrent(true);

		// Save Class
		try {
			schoolClass = classRepo.save(schoolClass);
			// Create and Set Timetable
			var timetable = new Timetable();
			timetable.setSchoolClass(schoolClass);
			timetable.setName(grade.getName().concat(" " + curriculum.getName()).concat(" " + form.getName()).concat(" " + academicYear.getName()));
			schoolClass.setTimetable(timetable);
			timetableRepo.save(timetable);
		} catch (DataIntegrityViolationException e) {
			throw new ClassAlreadyExistException("Class already exists.");
		}
	}

	@Override
	public SchoolClassInfoDto getClassDetails(long id) {
		var schoolClass = classRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Class does not exists."));
		
		var classDto = new SchoolClassListDto(schoolClass.getId(), schoolClass.getName(),
				schoolClass.getGrade().getName(), schoolClass.getAcademicYear().getName(),
				schoolClass.getCurriculum().getName(), schoolClass.isCurrent());
		
		var studentDtos = enrollmentService.findEnrolledStudentsByClassId(id);
		
		var exams = examService.getExamsByClassId(id);
		
		return new SchoolClassInfoDto(classDto, studentDtos, exams);
	}

	@Override
	public List<StudentRegisterClassMetadataDto> findClassByAcademicYearAndId(int academicYearId, int gradeId,
			int curriculumId) {
		var classes = classRepo.findByAcademicYearIdAndGradeIdAndCurriculumId(academicYearId, gradeId, curriculumId);
		return classes;
	}

	@Override
	public PaginationResponse<SchoolClassListDto> getClassList(int pageNo, int pageSize, Integer academicYearId,
			Integer gradeId, Integer curriculumId, Boolean isCurrent) {

		Pageable pageable = PageRequest.of(pageNo, pageSize);

		var classPage = classRepo.findFilteredClass(academicYearId, gradeId, curriculumId, isCurrent, pageable);
		var content = classPage.getContent().stream().map(sc -> mapToDto(sc)).toList();

		return new PaginationResponse<SchoolClassListDto>(content, pageNo, pageSize, classPage.getTotalPages(),
				classPage.getTotalElements());
	}

	@Override
	@Transactional
	public void deleteClass(long id) {
		if (enrollmentService.existsBySchoolClassId(id)) {
			throw new ClassBeingReferencedException(
					"Class have enrollments. Only classes without any enrollment can be deleted.");
		}
		classRepo.deleteById(id);
	}
	
	@Override
	public AddAcademicYearMetadata getMetadata() {
		return new AddAcademicYearMetadata(gradeService.getAllGrades(), academicYearService.getUpcomingYears(),
				curriculumService.getCurriculums());
	}

	@Override
	@Transactional
	public void changeStatus(long id, boolean status) {
		classRepo.changeStatus(id, status);
	}

	@Override
	public TeacherClassDetailsDto getTeacherClassDetails(long classId, long teacherId, String subjectCode) {
		var schoolClass = classRepo.getTeacherClassDetails(classId, subjectCode);
		var subject = subjectRepo.findById(subjectCode).orElseThrow(() -> new ResourceNotFoundException("Subject not found."));
		var days = periodRepo.getDayofWeekByTimetableIdAndTeacherIdAndSubjectCode(classId, teacherId, subjectCode).stream().map(DayOfWeek::name).toList();
		return mapToTeacherClassDetails(schoolClass, subject.getName(), days);
	}
	
	private SchoolClassListDto mapToDto(SchoolClass entity) {
		return new SchoolClassListDto(entity.getId(), entity.getName(), entity.getGrade().getName(),
				entity.getAcademicYear().getName(), entity.getCurriculum().getName(), entity.isCurrent());
	}
	
	private TeacherClassDetailsDto mapToTeacherClassDetails(SchoolClass entity, String subject, List<String> days) {
		return new TeacherClassDetailsDto(entity.getAcademicYear().getName(), entity.getName(), subject, entity.getCurriculum().getName(), days);
	}

	@Override
	public List<TeacherClassListDto> getClassListByTeacher(long teacherId, boolean isCurrent, String curriculum) {
		return classRepo.findTeacherClassList(teacherId, isCurrent, curriculum);
	}

	@Override
	public StudentClassDetailsDto getStudentClassDetails(String subjectCode, long classId) {
		var classSchedule = periodRepo.getScheduleForClass(subjectCode, classId);
		var subjectTeacher = periodRepo.findDistinctBySubjectCodeAndTimetableId(subjectCode, classId);
		if(subjectTeacher == null) {
			return new StudentClassDetailsDto(null, null, null, null);
		}
		return new StudentClassDetailsDto(subjectTeacher.getSubjectName(), subjectTeacher.getSubjectCode(), subjectTeacher.getTeacherName(), classSchedule);
	}
}
