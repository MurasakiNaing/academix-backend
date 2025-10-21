package com.academix.lms.model.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.teacher.output.StudentAssignmentSubmissionDto;
import com.academix.lms.model.entity.AssignmentSubmission;

public interface AssignmentSubmissionRepository extends JpaRepository<AssignmentSubmission, Long> {

	AssignmentSubmission findByAssignmentIdAndEnrollmentId(long id, long materialId);
	
	@Query("SELECT s.fileUrls FROM AssignmentSubmission s WHERE s.id = :id")
	List<String> findFileUrlsById(long id);

	@Query("""
				SELECT s FROM AssignmentSubmission s
				WHERE s.assignment.id = :assignmentId AND s.enrollment.id = :enrollmentId
			""")
	AssignmentSubmission getSubmissionAttachments(long assignmentId, long enrollmentId);

	@Query("""
			SELECT new com.academix.lms.model.dto.teacher.output.StudentAssignmentSubmissionDto(submission.id, e.id, s.name, submission.score, submission.feedback, submission.submittedTime)
			FROM Enrollment e
			JOIN e.student s
			LEFT JOIN AssignmentSubmission submission ON submission.enrollment.id = e.id AND submission.assignment.id = :assignmentId
			WHERE e.schoolClass.id = :classId
			""")
	List<StudentAssignmentSubmissionDto> getSubmissionsForAssignment(long assignmentId, long classId);
	
	@Modifying
	@Query("""
			UPDATE AssignmentSubmission s set s.score = :score, s.feedback = :feedback, s.gradedTime = :gradedTime where s.id = :submissionId
			""")
	void gradeAssignment(int score, String feedback, long submissionId, LocalDateTime gradedTime);
	
	@Query("""
			SELECT CASE
				WHEN s.gradedTime IS NOT NULL THEN TRUE
				ELSE FALSE
			END
			FROM AssignmentSubmission s
			WHERE s.assignment.id = :assignmentId
			AND s.enrollment.student.email = :email
			""")
	Boolean isSubmissionGraded(long assignmentId, String email);
}
