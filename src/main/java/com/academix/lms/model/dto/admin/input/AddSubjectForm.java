package com.academix.lms.model.dto.admin.input;

import lombok.Data;

@Data
public class AddSubjectForm {

	private String code;
	private String name;
	private int curriculumId;
	private int gradeId;

}
