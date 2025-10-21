package com.academix.lms.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.model.dto.student.input.AssignmentSubmissionForm;
import com.academix.lms.model.dto.student.output.SubmissionDetailsDto;
import com.academix.lms.model.dto.student.output.AssignmentSubmissionAttachmentsDto;
import com.academix.lms.model.dto.teacher.input.GradeAssignmentForm;
import com.academix.lms.model.dto.teacher.output.StudentAssignmentSubmissionDto;

public interface AssignmentSubmissionService {

	void saveSubmission(AssignmentSubmissionForm form, List<MultipartFile> files);

	AssignmentSubmissionAttachmentsDto getSubmittedAttachments(long assignmentId, long enrollmentId);
	
	List<StudentAssignmentSubmissionDto> getStudentsSubmissions(long materialId, long classId);
	
	void gradeAssignment(GradeAssignmentForm form);
	
	SubmissionDetailsDto getSubmissionDetails(long assignmentId, long enrollmentId);
	
}
