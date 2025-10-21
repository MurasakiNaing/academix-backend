package com.academix.lms.controller.admin;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.admin.input.AddGradeForm;
import com.academix.lms.model.dto.admin.output.GradeListDto;
import com.academix.lms.service.GradeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/grade")
public class GradeController {

	private final GradeService gradeService;

	@GetMapping
	ResponseEntity<List<GradeListDto>> getGrades() {
		var gradeList = gradeService.getGradesList();
		return ResponseEntity.ok(gradeList);
	}

	@PostMapping("/add")
	ResponseEntity<Map<String, String>> addGrade(@RequestBody AddGradeForm form) {
		gradeService.addGrade(form);
		return ResponseEntity.ok(Map.of("message", "Grade Added Successfully."));
	}

}
