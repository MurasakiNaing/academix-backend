package com.academix.lms.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.model.dto.teacher.input.AddResourceForm;
import com.academix.lms.model.dto.teacher.output.ResourcePreviewDto;

public interface ResourceService {

	void addResource(AddResourceForm form, List<MultipartFile> files);
	
	List<ResourcePreviewDto> getResourcePreview(long classId, String subjectCode);
	
}
