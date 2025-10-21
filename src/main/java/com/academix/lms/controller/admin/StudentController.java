package com.academix.lms.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.admin.output.StudentDetailsDto;
import com.academix.lms.model.dto.admin.output.StudentListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.StudentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/students")
public class StudentController {

	private final StudentService service;
	
	@GetMapping
	ResponseEntity<PaginationResponse<StudentListDto>> allStudents(
			@RequestParam(defaultValue = "0", required = false) int pageNo,
			@RequestParam(defaultValue = "10", required = false) int pageSize
		) {
		return ResponseEntity.ok(service.getAllStudents(pageNo, pageSize));
	}
	
	@GetMapping("{id}")
	ResponseEntity<StudentDetailsDto> studentDetails(@PathVariable Long id) {
		var dto = service.findById(id);
		return ResponseEntity.ok(dto);
	}
}
