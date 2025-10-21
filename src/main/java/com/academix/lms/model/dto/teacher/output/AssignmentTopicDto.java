package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface AssignmentTopicDto {
	long getId();
	String getTitle();
	TopicDtoInter getTopic();
	LocalDate getPostedDate();
	LocalDateTime getDeadline();
}
