package com.academix.lms.controller.teacher;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceRemovedResponse;
import com.academix.lms.service.MaterialService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/materials")
public class MaterialController {
	
	private final MaterialService materialService;
	
	@DeleteMapping("/delete/{type}/{id}")
	ResponseEntity<ResourceRemovedResponse> deleteMaterial(@PathVariable String type, @PathVariable long id) {
		materialService.delteMaterial(type, id);
		return ResponseEntity.ok(new ResourceRemovedResponse(type + " removed."));
	}
}
