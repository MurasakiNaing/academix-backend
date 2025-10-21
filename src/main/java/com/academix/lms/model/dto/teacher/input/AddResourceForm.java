package com.academix.lms.model.dto.teacher.input;

import java.util.List;

import com.academix.lms.consts.enums.UploadType;

import lombok.Data;

@Data
public class AddResourceForm {

	private Long id;
	private String title;
	private Long schoolClassId;
	private String subjectCode;
	private String description;
	private List<String> linkUrls;
	private Long topicId;
	private UploadType uploadType;
	
}
