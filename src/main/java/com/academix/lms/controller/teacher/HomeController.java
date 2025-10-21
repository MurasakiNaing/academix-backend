package com.academix.lms.controller.teacher;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.shared.dto.UserDashboardDto;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher")
public class HomeController {
	
	private final TeacherService teacherService;
	
	@GetMapping
	ResponseEntity<UserDashboardDto> dashboard() {
		var email = SecurityContextHolder.getContext().getAuthentication().getName();
		var result = teacherService.getDashboardData(email);
		return ResponseEntity.ok(result);
	}

}
