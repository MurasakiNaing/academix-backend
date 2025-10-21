package com.academix.lms.controller.teacher;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.teacher.input.AddTopicForm;
import com.academix.lms.model.dto.teacher.output.TopicDto;
import com.academix.lms.service.TopicService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/topics")
public class TopicController {

	private final TopicService topicService;
	
	@GetMapping("{classId}/{subjectCode}")
	ResponseEntity<List<TopicDto>> getTopics(@PathVariable long classId, @PathVariable String subjectCode) {
		return ResponseEntity.ok(topicService.getTopics(classId, subjectCode));
	}
	
	@PostMapping("/add")
	ResponseEntity<ResourceAddedResponse> addTopic(@Valid @RequestBody AddTopicForm form) {
		topicService.addTopic(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Topic created."));
	}
	
}
