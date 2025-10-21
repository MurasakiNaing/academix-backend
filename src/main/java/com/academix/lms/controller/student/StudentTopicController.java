package com.academix.lms.controller.student;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.teacher.output.TopicDto;
import com.academix.lms.service.TopicService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student/topics")
public class StudentTopicController {

	private final TopicService topicService;
	
	@GetMapping("{classId}/{subjectCode}")
	ResponseEntity<List<TopicDto>> getTopics(@PathVariable long classId, @PathVariable String subjectCode) {
		return ResponseEntity.ok(topicService.getTopics(classId, subjectCode));
	}
	
}
