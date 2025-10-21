package com.academix.lms.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.service.ProfileImageService;
import com.academix.lms.service.StudentService;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfileImageServiceImpl implements ProfileImageService {

	private final StudentService studentService;
	private final TeacherService teacherService;
	
	@Override
	public Resource getProfileImage(String role, long id) throws IOException {
		Path path;
		String profilePath;
		
		if(role.equalsIgnoreCase("student")) {
			profilePath = studentService.getProfileImageById(id);
		} else if(role.equalsIgnoreCase("teacher")) {
			profilePath = teacherService.getProfileImageById(id);
		} else {
			return null;
		}
		
		if(profilePath == null) {
			profilePath = "images/default-profile.png";
		}
		
		path = Paths.get(profilePath);
		if(!Files.exists(path)) {
			throw new ResourceNotFoundException("Resource not found");
		}
		
		return  new UrlResource(path.toUri());
	}

}
