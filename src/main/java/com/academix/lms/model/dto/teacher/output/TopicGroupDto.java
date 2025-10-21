package com.academix.lms.model.dto.teacher.output;

import java.util.List;

import com.academix.lms.model.shared.dto.MaterialPreviewDto;

public record TopicGroupDto(
		Long topicId,
		String topicName,
		List<MaterialPreviewDto> materials
		) {

}
