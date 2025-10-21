package com.academix.lms.model.dto.teacher.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddTopicForm {

	@NotNull(message = "Topic name cannot be empty.")
	private String topicName;
	@NotNull(message = "Class ID is required.")
	private Long schoolClassId;
	@NotBlank(message = "Subject code is required.")
	private String subjectCode;
	
}
