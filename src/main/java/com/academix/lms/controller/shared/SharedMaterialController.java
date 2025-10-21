package com.academix.lms.controller.shared;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.teacher.output.MaterialDetailsDto;
import com.academix.lms.model.dto.teacher.output.TopicGroupDto;
import com.academix.lms.service.MaterialService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/materials")
public class SharedMaterialController {

	private final MaterialService materialService;
	
	@GetMapping("/{id}/{subjectCode}")
	ResponseEntity<List<TopicGroupDto>> getClassResources(@PathVariable long id, @PathVariable String subjectCode, @RequestParam(required = false) Long topicId) {
		return ResponseEntity.ok(materialService.getMaterialsGroupedByTopicSorted(id, subjectCode, topicId));
	}
	
	@GetMapping("/{type}/{materialId}/details")
	ResponseEntity<MaterialDetailsDto> getMaterialDetails(@PathVariable String type, @PathVariable long materialId) {
		return ResponseEntity.ok(materialService.getMaterialDetails(type, materialId));
	}
	
	@GetMapping("file")
	ResponseEntity<Resource> getFilesForMaterial(@RequestParam String fileUrl) {
		try {
			var resource = materialService.getFile(fileUrl);
			String contentType = Files.probeContentType(Paths.get(resource.getFilename()));
			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
		} catch (IOException e) {
			return ResponseEntity.notFound().build();
		}
	}
}
