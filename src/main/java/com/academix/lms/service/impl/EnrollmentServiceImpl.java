package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.academix.lms.exception.ActiveEnrolledClassExistException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.EnrollStudentForm;
import com.academix.lms.model.dto.admin.input.StudentRegisterForm;
import com.academix.lms.model.dto.admin.output.CurrentEnrollmentDto;
import com.academix.lms.model.dto.admin.output.PreviousEnrollmentListDto;
import com.academix.lms.model.dto.admin.output.StudentListDto;
import com.academix.lms.model.dto.admin.output.SubjectRecordDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDtoBrief;
import com.academix.lms.model.dto.teacher.output.StudentByClassAndSubjectQueryResult;
import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsStudentDto;
import com.academix.lms.model.entity.Enrollment;
import com.academix.lms.model.entity.EnrollmentSubject;
import com.academix.lms.model.entity.SchoolClass;
import com.academix.lms.model.entity.Student;
import com.academix.lms.model.entity.id.EnrollmentSubjectId;
import com.academix.lms.model.repo.EnrollmentRepository;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.StudentRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TimetablePeriodRepository;
import com.academix.lms.model.shared.dto.UserDashboardDto;
import com.academix.lms.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EnrollmentServiceImpl implements EnrollmentService {

	private final EnrollmentRepository enrollmentRepo;
	private final SchoolClassRepository classRepo;
	private final SubjectRepository subjectRepo;
	private final TimetablePeriodRepository periodRepo;
	private final StudentRepository studentRepo;

	@Override
	public void enrollStudent(EnrollStudentForm form) {
		var activeEnrollment = enrollmentRepo.findActiveEnrollmentByEmail(form.getEmail());
		if (activeEnrollment.isPresent()) {
			throw new ActiveEnrolledClassExistException("Student have active enrolled class.");
		}
		var enrollment = new Enrollment();
		var student = studentRepo.findByEmail(form.getEmail());
		if (student != null) {
			enrollment.setStudent(student);
		} else {
			throw new ResourceNotFoundException("Student not found. If the student is new use register student.");
		}
		var schoolClass = classRepo.findById(form.getClassId())
				.orElseThrow(() -> new ResourceNotFoundException("School class does not exists."));
		enrollment.setSchoolClass(schoolClass);

		var subjectList = new ArrayList<EnrollmentSubject>();

		for (var code : form.getSubjects()) {
			var subject = subjectRepo.findById(code)
					.orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
			var es = new EnrollmentSubject();
			es.setEnrollment(enrollment);
			es.setSubject(subject);
			es.setId(new EnrollmentSubjectId());

			es.getId().setEnrollmentId(null);
			es.getId().setSubjectCode(subject.getCode());

			subjectList.add(es);
		}

		enrollment.setSubjects(subjectList);
		enrollmentRepo.save(enrollment);
	}

	@Override
	@Transactional
	public void enrollStudent(StudentRegisterForm form, Student student) {
		Enrollment enrollment = new Enrollment();
		enrollment.setStudent(student);

		// Get Class for Student to Enroll
		SchoolClass schoolClass = classRepo.findById(form.getClassId())
				.orElseThrow(() -> new ResourceNotFoundException("Class does not exist."));

		// Set Class
		enrollment.setSchoolClass(schoolClass);

		// Search for subjects
		var subjectList = new ArrayList<EnrollmentSubject>();

		for (var code : form.getSubjectCodes()) {
			var subject = subjectRepo.findById(code)
					.orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
			var es = new EnrollmentSubject();
			es.setEnrollment(enrollment);
			es.setSubject(subject);
			es.setId(new EnrollmentSubjectId());

			es.getId().setEnrollmentId(null);
			es.getId().setSubjectCode(subject.getCode());

			subjectList.add(es);
		}

		// Set subjects
		enrollment.setSubjects(subjectList);

		// Save enrollment
		enrollmentRepo.save(enrollment);
	}

	@Override
	public boolean existsBySchoolClassId(long id) {
		return enrollmentRepo.existsBySchoolClassId(id);
	}

	@Override
	public List<StudentListDto> findEnrolledStudentsByClassId(long id) {
		var dtoList = enrollmentRepo.findBySchoolClassId(id).stream().map(e -> new StudentListDto(e.getId(),
				e.getStudent().getName(), e.getStudent().getEmail(), e.getStudent().getEmail())).toList();
		return dtoList;
	}

	@Override
	public List<StudentByClassAndSubjectQueryResult> findByClassIdAndSubjectCode(long id, String code) {
		return enrollmentRepo.findBySchoolClassIdAndSubjects_SubjectCode(id, code);
	}

	@Override
	public List<TeacherClassDetailsStudentDto> getStudetnsBySubjectAndClass(long classId, String subjectCode) {
		var queryRes = findByClassIdAndSubjectCode(classId, subjectCode);
		var li = queryRes.stream().map(r -> {
			String profileUrl = ServletUriComponentsBuilder.fromCurrentContextPath().path("/images/")
					.path(r.getStudentProfileImage() != null ? r.getStudentProfileImage() : "default-profile.png")
					.toUriString();
			var dto = new TeacherClassDetailsStudentDto(r.getId(), r.getStudentName(), r.getStudentEmail(), profileUrl);
			return dto;
		}).toList();
		return li;
	}

	@Override
	public List<ExamResultRowDto> getExamResults(long classId, long examId) {
		return enrollmentRepo.getExamResultRows(classId, examId);
	}

	@Override
	public List<ExamResultRowDtoBrief> getExamResultsForGradeTable(long classId, String subjectCode) {
		return enrollmentRepo.getExamResultsForGradeTable(classId, subjectCode);
	}

	@Override
	public UserDashboardDto getDashboardData(String email) {
		var classes = enrollmentRepo.getStudentClasses(email);
		var upcoming = periodRepo.findUpcomingPeriodOfStudent(email, LocalDate.now().getDayOfWeek(),
				LocalTime.of(9, 0));
		return new UserDashboardDto(classes, upcoming);
	}

	@Override
	public Long getIdByClassAndEmail(long classId, String email) {
		return enrollmentRepo.getIdBySchoolClassIdAndStudentEmail(classId, email);
	}

	@Override
	public Long findActiveEnrollment(String email) {
		return enrollmentRepo.findActiveEnrollmentIdByEmail(email);
	}

	@Override
	public CurrentEnrollmentDto getCurrentEnrollmentDetails(long id) {
		var enrollment = enrollmentRepo.findByStudentIdAndSchoolClassIsCurrentTrue(id);
		if(enrollment == null) {
			return null;
		}
		var schoolClass = enrollment.getSchoolClass();
		var subjectDtos = enrollment.getSubjects().stream().filter(sub -> sub.getSubject().isRemoved() == false)
				.map(s -> new SubjectRecordDto(s.getSubject().getCode(), s.getSubject().getName())).toList();
		return new CurrentEnrollmentDto(schoolClass.getName(), schoolClass.getGrade().getName(),
				schoolClass.getAcademicYear().getName(), schoolClass.getCurriculum().getName(), subjectDtos);
	}

	@Override
	public List<PreviousEnrollmentListDto> getPreviousEnrollments(long id) {		
		return enrollmentRepo.findPreviousEnrollmentsById(id);
	}

}
