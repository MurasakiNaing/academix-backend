package com.academix.lms.controller.student;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.student.input.AssignmentSubmissionForm;
import com.academix.lms.model.dto.student.output.SubmissionDetailsDto;
import com.academix.lms.model.dto.student.output.AssignmentSubmissionAttachmentsDto;
import com.academix.lms.service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student/assignment")
public class AssignmentSubmissionController {
	
	private final AssignmentSubmissionService submissionService;
	
	@PostMapping("/submission")
	ResponseEntity<ResourceAddedResponse> submitAssignment(@RequestPart AssignmentSubmissionForm form, @RequestPart(value = "files", required = false) List<MultipartFile> files) {
		submissionService.saveSubmission(form, files);
		return ResponseEntity.ok(new ResourceAddedResponse("Assignment submitted."));
	}
	
	@GetMapping("{assignmentId}/submitted/{enrollmentId}")
	ResponseEntity<AssignmentSubmissionAttachmentsDto> getSubmittedAttachments(@PathVariable Long assignmentId, @PathVariable Long enrollmentId) {
		return ResponseEntity.ok(submissionService.getSubmittedAttachments(assignmentId, enrollmentId));
	}
	
	@GetMapping("{assignmentId}/submission/{enrollmentId}")
	ResponseEntity<SubmissionDetailsDto> submissionDetails(@PathVariable Long assignmentId, @PathVariable Long enrollmentId) {
		return ResponseEntity.ok(submissionService.getSubmissionDetails(assignmentId, enrollmentId));
	}
}
