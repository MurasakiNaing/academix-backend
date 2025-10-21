package com.academix.lms.controller.admin;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.controller.response.ResourceRemovedResponse;
import com.academix.lms.model.dto.admin.input.AddCurriculumForm;
import com.academix.lms.model.dto.admin.output.CurriculumDto;
import com.academix.lms.service.CurriculumService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/curriculum")
public class CurriculumController {
	
	private final CurriculumService curriculumService;
	
	@GetMapping
	ResponseEntity<List<CurriculumDto>> getCurriculums() {
		return ResponseEntity.ok(curriculumService.getCurriculums());
	}
	
	@PostMapping("/add")
	ResponseEntity<ResourceAddedResponse> addCurriculum(@RequestBody AddCurriculumForm form) {
		curriculumService.addCurriculum(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Curriculum added successfully."));
	}
	
	@DeleteMapping("/delete/{id}")
	ResponseEntity<ResourceRemovedResponse> deleteCurriculum(@PathVariable int id) {
		curriculumService.deleteCurriculum(id);
		return ResponseEntity.ok(new ResourceRemovedResponse("Curriculum removed successfully."));
	}

}
