package com.academix.lms.model.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.admin.output.PreviousEnrollmentListDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDtoBrief;
import com.academix.lms.model.dto.teacher.output.StudentByClassAndSubjectQueryResult;
import com.academix.lms.model.dto.teacher.output.StudentEnrollmentIdNameDto;
import com.academix.lms.model.entity.Enrollment;
import com.academix.lms.model.shared.dto.UserClassesDto;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
	
	@Query("""
		    SELECT e.id FROM Enrollment e 
			WHERE e.schoolClass.id = :classId 
		    AND e.student.email = :email
		""")
	Long getIdBySchoolClassIdAndStudentEmail(long classId, String email);
	
	boolean existsBySchoolClassId(long id);
	
	List<Enrollment> findBySchoolClassId(long id);
	
	List<StudentByClassAndSubjectQueryResult> findBySchoolClassIdAndSubjects_SubjectCode(long id, String code);
	
	@Query("""
			SELECT new com.academix.lms.model.dto.teacher.output.StudentEnrollmentIdNameDto(e.id, e.student.name) FROM Enrollment e
			JOIN e.subjects es
			WHERE e.schoolClass.id = :classId
			AND es.subject.code = :code
			""")
	List<StudentEnrollmentIdNameDto> findEnrollmentIdAndNameByClassIdAndSubjectCode(long classId, String code);
	
	@Query("""
			SELECT new com.academix.lms.model.dto.teacher.output.ExamResultRowDto(e.id, s.name, er.id, er.score, er.feedback)
			FROM Enrollment e
			JOIN e.student s
			LEFT JOIN ExamResult er ON er.enrollment.id = e.id AND er.exam.id = :examId
			WHERE e.schoolClass.id = :classId
			""")
	List<ExamResultRowDto> getExamResultRows(long classId, long examId);
	
	@Query("""
		    SELECT new com.academix.lms.model.dto.teacher.output.ExamResultRowDtoBrief(e.id, s.name, ex.id, ex.name, er.score)
		    FROM Enrollment e
		    JOIN e.student s
		    CROSS JOIN Exam ex
		    JOIN ex.classes c
		    LEFT JOIN ExamResult er ON er.enrollment.id = e.id AND er.exam.id = ex.id
		    WHERE e.schoolClass.id = :classId
		    AND c.id = :classId
		    AND ex.subject.code = :subjectCode
		""")
	List<ExamResultRowDtoBrief> getExamResultsForGradeTable(long classId, String subjectCode);
	
	@Query("""
			SELECT new com.academix.lms.model.shared.dto.UserClassesDto(sc.id, sc.academicYear.name, sc.name, sub.code, sub.name, sub.curriculum.name) FROM Enrollment e
			JOIN e.schoolClass sc
			JOIN e.subjects es
			JOIN es.subject sub
			WHERE e.student.email = :email
			AND sc.isCurrent = true
			AND es.active = true
			""")
	List<UserClassesDto> getStudentClasses(String email);
	
	@Query("""
			SELECT e.id FROM Enrollment e
			WHERE e.schoolClass.isCurrent = true
			AND e.student.email = :email
			""")
	Long findActiveEnrollmentIdByEmail(String email);
	
	boolean existsBySubjects_SubjectCode(String code);
	
	@Query("SELECT e from Enrollment e WHERE e.schoolClass.isCurrent = true AND e.student.email = :email")
	Optional<Enrollment> findActiveEnrollmentByEmail(String email);
	
	Enrollment findByStudentIdAndSchoolClassIsCurrentTrue(long studentId);
	
	@Query("""
			SELECT new com.academix.lms.model.dto.admin.output.PreviousEnrollmentListDto(sc.name, sc.grade.name, sc.academicYear.name, sc.curriculum.name) from Enrollment e
			JOIN e.schoolClass sc
			WHERE e.student.id = :studentId
			AND sc.isCurrent = false
			""")
	List<PreviousEnrollmentListDto> findPreviousEnrollmentsById(long studentId);
}
