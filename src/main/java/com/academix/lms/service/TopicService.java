package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.teacher.input.AddTopicForm;
import com.academix.lms.model.dto.teacher.output.TopicDto;

public interface TopicService {
	List<TopicDto> getTopics(long schoolClassId, String subjectCode);
	void addTopic(AddTopicForm form);
}
