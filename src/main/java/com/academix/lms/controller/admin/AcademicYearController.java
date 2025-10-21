package com.academix.lms.controller.admin;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.admin.input.AddAcademicYearForm;
import com.academix.lms.model.dto.admin.output.AcademicYearListDto;
import com.academix.lms.service.AcademicYearService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/academic-year")
public class AcademicYearController {

	private final AcademicYearService academicYearService;
	
	@GetMapping
	ResponseEntity<List<AcademicYearListDto>> getAcademicYears() {
		var res = academicYearService.getAcademicYearsList();
		return ResponseEntity.ok(res);
	}
	
	@PostMapping("/add")
	ResponseEntity<ResourceAddedResponse> addAcademicYear(@RequestBody AddAcademicYearForm form) {
		academicYearService.addAcademicYear(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Academic Year added successfully."));
	}
	
}
