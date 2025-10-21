package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddExamForm;
import com.academix.lms.model.dto.admin.output.AddExamMetadata;
import com.academix.lms.model.dto.admin.output.ExamClassListDto;
import com.academix.lms.model.dto.teacher.output.ExamBriefDto;
import com.academix.lms.model.dto.admin.output.AdminExamDetailsDto;
import com.academix.lms.model.entity.Exam;
import com.academix.lms.model.repo.ExamRepository;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.shared.dto.ExamDetailsDto;
import com.academix.lms.model.shared.dto.ExamListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.AcademicYearService;
import com.academix.lms.service.CurriculumService;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.ExamService;
import com.academix.lms.service.GradeService;
import com.academix.lms.service.SubjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExamServiceImpl implements ExamService {

	private final ExamRepository examRepo;
	private final SubjectService subjectService;
	private final GradeService gradeService;
	private final CurriculumService curriculumService;
	private final AcademicYearService academicYearService;
	private final SchoolClassRepository schoolClassRepo;
	private final EnrollmentService enrollmentService;

	@Override
	@Transactional
	public void addExam(AddExamForm form) {
		var exam = new Exam();
		var subject = subjectService.findBySubjectCode(form.getSubjectCode());
		var grade = gradeService.findGradeById(form.getGradeId());
		exam.setSubject(subject);
		exam.setGrade(grade);
		exam.setDate(form.getDate());
		exam.setStartTime(form.getStartTime());
		exam.setName(form.getName());
		exam.setDuration(form.getDuration());

		// Get Classes Valid for exam.
		var classes = schoolClassRepo.findByAcademicYearIdAndGradeId(form.getAcademicYearId(), form.getGradeId());
		exam.setClasses(classes);

		examRepo.save(exam);
	}

	@Override
	public PaginationResponse<ExamListDto> getExamList(int pageNo, int pageSize, Integer gradeId, Integer curriculumId,
			Integer academicYearId, String subjectId, LocalDate from, LocalDate to, boolean status) {

		var pageable = PageRequest.of(pageNo, pageSize);
		var pagedResult = examRepo.getExamList(gradeId, curriculumId, academicYearId, subjectId, from, to, status,
				pageable);

		var content = pagedResult.stream().map(e -> mapToListDto(e)).toList();

		return new PaginationResponse<ExamListDto>(content, pageNo, pageSize, pagedResult.getTotalPages(),
				pagedResult.getTotalElements());
	}

	@Override
	public AddExamMetadata getAddExamMeta() {
		var curriculums = curriculumService.getCurriculums();
		var grades = gradeService.getAllGrades();
		var academicYears = academicYearService.getCurrentAcademicYears();

		return new AddExamMetadata(curriculums, grades, academicYears);
	}

	@Override
	public List<ExamListDto> getExamsByClassId(long id) {
		return examRepo.findByClasses_Id(id).stream().map(c -> mapToListDto(c)).toList();
	}

	@Override
	public AdminExamDetailsDto getExamDetails(long id) {
		var exam = examRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Exam does not exist."));
		var detailsDto = mapToExamDetailsDto(exam);
		return detailsDto;
	}
	
	@Override
	public List<ExamListDto> getExamsByClassAndSubject(long classId, String subject) {
		return examRepo.findByClassAndSubject(classId, subject);
	}
	
	@Override
	public ExamDetailsDto getTeacherExamDetails(long examId, String subjectCode) {
		var examDetails = examRepo.getTeacherExamDetails(examId, subjectCode);
		if(examDetails == null) {
			throw new ResourceNotFoundException("Invalid exam for given class and subject or Exam does not exists.");
		}
		return examDetails;
	}

	private ExamListDto mapToListDto(Exam entity) {
		return new ExamListDto(entity.getId(), entity.getName(), entity.getSubject().getCode(),
				entity.getSubject().getName(), entity.getGrade().getName(), entity.getDate(), entity.getStartTime());
	}

	private AdminExamDetailsDto mapToExamDetailsDto(Exam entity) {

		var classList = entity.getClasses().stream().map(sc -> {
			var studentCount = enrollmentService.findByClassIdAndSubjectCode(sc.getId(), entity.getSubject().getCode()).size();
			return new ExamClassListDto(sc.getId(), sc.getName(), studentCount);
		}).toList();

		return new AdminExamDetailsDto(entity.getId(), entity.getName(), entity.getSubject().getCurriculum().getName(),
				entity.getSubject().getCode(), entity.getSubject().getName(), entity.getGrade().getName(),
				entity.getDate(), entity.getStartTime(), entity.getDuration(), classList);
	}

	@Override
	public List<ExamBriefDto> findByClassAndSubject(long classId, String subjectCode) {
		return examRepo.findExamBriefDtoByClassAndSubject(classId, subjectCode);
	}

}
