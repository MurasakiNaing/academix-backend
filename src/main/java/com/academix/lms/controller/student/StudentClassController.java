package com.academix.lms.controller.student;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.student.output.StudentClassDetailsDto;
import com.academix.lms.service.SchoolClassService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student/classes")
public class StudentClassController {

	private final SchoolClassService schoolClassService;
	
	@GetMapping("{classId}/{subjectCode}")
	ResponseEntity<StudentClassDetailsDto> getClassDetails(@PathVariable long classId, @PathVariable String subjectCode) {
		return ResponseEntity.ok(schoolClassService.getStudentClassDetails(subjectCode, classId));
	}
	
}
