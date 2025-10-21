package com.academix.lms.controller.student;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.shared.dto.TimetableDto;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.TimetableService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student/timetable")
public class StudentTimetableController {
	
	private final TimetableService timetableService;
	private final EnrollmentService enrollmentService;
	
	@GetMapping
	ResponseEntity<TimetableDto> getStudentTimetable() {
		var email = SecurityContextHolder.getContext().getAuthentication().getName();
		var enrollmentId = enrollmentService.findActiveEnrollment(email);
		return ResponseEntity.ok(timetableService.getStudentTimetable(enrollmentId));
	}
	
}
