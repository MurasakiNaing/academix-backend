package com.academix.lms.controller.teacher;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.teacher.input.GradeAssignmentForm;
import com.academix.lms.model.dto.teacher.output.StudentAssignmentSubmissionDto;
import com.academix.lms.service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/assignment/submission")
public class TeacherAssignmentSubmissionController {

	private final AssignmentSubmissionService submissionService;
	
	@GetMapping("{materialId}/{classId}")
	ResponseEntity<List<StudentAssignmentSubmissionDto>> getStudentsSubmissions(@PathVariable Long materialId, @PathVariable Long classId) {
		return ResponseEntity.ok(submissionService.getStudentsSubmissions(materialId, classId));
	}
	
	@PostMapping
	ResponseEntity<ResourceAddedResponse> gradeStudent(@RequestBody GradeAssignmentForm form) {
		System.out.println(form);
		submissionService.gradeAssignment(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Student graded."));
	}
	
}
