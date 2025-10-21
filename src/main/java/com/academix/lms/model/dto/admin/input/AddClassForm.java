package com.academix.lms.model.dto.admin.input;

import lombok.Data;

@Data
public class AddClassForm {

	private String name;
	private int gradeId;
	private int academicYearId;
	private int curriculumId;
	
}
