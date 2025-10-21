package com.academix.lms.service.impl;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.exception.TopicAlreadyExistsException;
import com.academix.lms.model.dto.teacher.input.AddTopicForm;
import com.academix.lms.model.dto.teacher.output.TopicDto;
import com.academix.lms.model.entity.Topic;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.TopicRepository;
import com.academix.lms.service.SubjectService;
import com.academix.lms.service.TopicService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TopicServiceImpl implements TopicService {

	private final TopicRepository topicRepo;
	private final SubjectService subjectService;
	private final SchoolClassRepository classRepo;
	
	@Override
	@Transactional
	public void addTopic(AddTopicForm form) {
		var topic = new Topic();
		topic.setName(form.getTopicName());
		
		var subject = subjectService.findBySubjectCode(form.getSubjectCode());
		topic.setSubject(subject);
		
		var schoolClass = classRepo.findById(form.getSchoolClassId()).orElseThrow(() -> new ResourceNotFoundException("Class does not exists."));
		topic.setSchoolClass(schoolClass);
		
		try {
			topicRepo.save(topic);
		} catch (DataIntegrityViolationException e) {
			throw new TopicAlreadyExistsException("Topic already exists in this class.");
		}
	}

	@Override
	public List<TopicDto> getTopics(long schoolClassId, String subjectCode) {
		return topicRepo.findBySchoolClassIdAndSubjectCode(schoolClassId, subjectCode).stream().map(t -> mapToDto(t)).toList();
	}
	
	private TopicDto mapToDto(Topic entity) {
		return new TopicDto(entity.getId(), entity.getName());
	}

}
