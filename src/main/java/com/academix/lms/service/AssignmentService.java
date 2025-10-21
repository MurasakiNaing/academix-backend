package com.academix.lms.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.model.dto.teacher.input.AddAssignmentForm;

public interface AssignmentService {

	void addAssignment(AddAssignmentForm form, List<MultipartFile> files);
	
}
