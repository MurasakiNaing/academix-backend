package com.academix.lms.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.admin.output.TeacherListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/teachers")
public class TeacherController {

	private final TeacherService teacherService;
	
	@GetMapping
	public ResponseEntity<PaginationResponse<TeacherListDto>> getTeachers(
			@RequestParam(defaultValue = "0", required = false) int pageNo,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(required = false) String subjectCode
			) {
		var res = teacherService.getTeachers(pageNo, pageSize, subjectCode);
		return ResponseEntity.ok(res);
	}
}
