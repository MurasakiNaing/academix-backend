package com.academix.lms.controller.shared;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.service.ProfileImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/profile/")
public class ProfileImageController {
	
	private final ProfileImageService profileImageService;
	
	@GetMapping("{role}/{id}")
	ResponseEntity<Resource> getProfileImage(@PathVariable String role, @PathVariable long id) {
		try {
			Resource resource = profileImageService.getProfileImage(role, id);
			String contentType = Files.probeContentType(Paths.get(resource.getFilename()));
			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
		} catch (IOException e) {
			return ResponseEntity.notFound().build();
		}
	}
	
}
