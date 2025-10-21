package com.academix.lms.controller.student;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.shared.dto.UserDashboardDto;
import com.academix.lms.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@RestController("StudentHomeController")
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class HomeController {

	private final EnrollmentService enrollmentService;
	
	@GetMapping
	ResponseEntity<UserDashboardDto> dashboard() {
		var email = SecurityContextHolder.getContext().getAuthentication().getName();
		return ResponseEntity.ok(enrollmentService.getDashboardData(email));
	}
	
}
