package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDate;

public interface ResourceTopicDto {

	long getId();
	String getTitle();
	TopicDtoInter getTopic();
	LocalDate getPostedDate();
	
}
