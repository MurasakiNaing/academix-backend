package com.academix.lms.controller.teacher;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.teacher.input.AddResourceForm;
import com.academix.lms.service.ResourceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/resources")
public class ResourceController {

	private final ResourceService resourceService;
	
	@PostMapping
	ResponseEntity<ResourceAddedResponse> addNewResource(@RequestPart("form") AddResourceForm form, @RequestPart(value = "files", required = false) List<MultipartFile> files) {
		resourceService.addResource(form, files);
		return ResponseEntity.ok(new ResourceAddedResponse("Material uploaded."));
	}
	
}
