package com.academix.lms.service;

import java.util.List;

import org.springframework.core.io.Resource;

import com.academix.lms.model.dto.teacher.output.MaterialDetailsDto;
import com.academix.lms.model.dto.teacher.output.TopicGroupDto;

public interface MaterialService {
	
	List<TopicGroupDto> getMaterialsGroupedByTopicSorted(long classId, String subjectCode, Long topicId);
	
	Resource getFile(String fileUrl);

	MaterialDetailsDto getMaterialDetails(String type, long materialId);

	void delteMaterial(String type, long id);
	
}
