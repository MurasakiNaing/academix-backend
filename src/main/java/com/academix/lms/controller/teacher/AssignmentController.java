package com.academix.lms.controller.teacher;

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
import com.academix.lms.model.dto.student.output.AssignmentSubmissionAttachmentsDto;
import com.academix.lms.model.dto.teacher.input.AddAssignmentForm;
import com.academix.lms.service.AssignmentService;
import com.academix.lms.service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/assignment")
public class AssignmentController {

	private final AssignmentService assignmentService;
	private final AssignmentSubmissionService submissionService;
	
	@PostMapping
	ResponseEntity<ResourceAddedResponse> addNewAssignment(@RequestPart("form") AddAssignmentForm form, @RequestPart(value = "files", required = false) List<MultipartFile> files) {
		assignmentService.addAssignment(form, files);
		return ResponseEntity.ok(new ResourceAddedResponse("Assignment uploaded."));
	}
	
	@GetMapping("{assignmentId}/submitted/{enrollmentId}")
	ResponseEntity<AssignmentSubmissionAttachmentsDto> getSubmittedAttachments(@PathVariable Long assignmentId, @PathVariable Long enrollmentId) {
		return ResponseEntity.ok(submissionService.getSubmittedAttachments(assignmentId, enrollmentId));
	}
}
