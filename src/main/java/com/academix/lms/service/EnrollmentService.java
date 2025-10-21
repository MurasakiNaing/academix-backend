package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.EnrollStudentForm;
import com.academix.lms.model.dto.admin.input.StudentRegisterForm;
import com.academix.lms.model.dto.admin.output.CurrentEnrollmentDto;
import com.academix.lms.model.dto.admin.output.PreviousEnrollmentListDto;
import com.academix.lms.model.dto.admin.output.StudentListDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDtoBrief;
import com.academix.lms.model.dto.teacher.output.StudentByClassAndSubjectQueryResult;
import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsStudentDto;
import com.academix.lms.model.entity.Student;
import com.academix.lms.model.shared.dto.UserDashboardDto;

public interface EnrollmentService {
	
	void enrollStudent(EnrollStudentForm form);
	
	Long getIdByClassAndEmail(long classId, String email);

	UserDashboardDto getDashboardData(String email);
	
	void enrollStudent(StudentRegisterForm form, Student student);
	
	boolean existsBySchoolClassId(long id);
	
	List<StudentListDto> findEnrolledStudentsByClassId(long id);
	
	List<StudentByClassAndSubjectQueryResult> findByClassIdAndSubjectCode(long id, String code);
	
	List<ExamResultRowDto> getExamResults(long classId, long examId);
	
	List<ExamResultRowDtoBrief> getExamResultsForGradeTable(long classId, String subjectCode);
	
	List<TeacherClassDetailsStudentDto> getStudetnsBySubjectAndClass(long classId, String subjectCode);
	
	Long findActiveEnrollment(String email);
	
	CurrentEnrollmentDto getCurrentEnrollmentDetails(long id);
	
	List<PreviousEnrollmentListDto> getPreviousEnrollments(long id);
}
