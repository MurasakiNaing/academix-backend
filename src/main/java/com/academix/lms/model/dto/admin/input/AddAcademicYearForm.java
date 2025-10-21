package com.academix.lms.model.dto.admin.input;

import lombok.Data;

@Data
public class AddAcademicYearForm {

	private String name;
	private int intakeMonth;
	private int durationInMonths;

}
