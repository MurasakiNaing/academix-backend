package com.academix.lms.controller.student;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student/enrollment")
public class StudentEnrollmentController {

	private final EnrollmentService enrollmentService;
	
	@GetMapping("{classId}")
	ResponseEntity<Long> getEnrollmentId(@PathVariable Long classId) {
		var email = SecurityContextHolder.getContext().getAuthentication().getName();
		return ResponseEntity.ok(enrollmentService.getIdByClassAndEmail(classId, email));
	}
	
}
