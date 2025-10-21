package com.academix.lms.model.dto.teacher.input;

import java.time.LocalDateTime;
import java.util.List;

import com.academix.lms.consts.enums.UploadType;

import lombok.Data;

@Data
public class AddAssignmentForm {

	Long id;
	private String title;
	private Long schoolClassId;
	private String subjectCode;
	private String description;
	private List<String> linkUrls;
	private Long topicId;
	private UploadType uploadType;
	private Integer points;
	private LocalDateTime deadline;
	
}
