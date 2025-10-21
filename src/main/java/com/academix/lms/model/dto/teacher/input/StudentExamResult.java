package com.academix.lms.model.dto.teacher.input;

import lombok.Data;

@Data
public class StudentExamResult {

	private long enrollmentId;
	private Long examResultId;
	private int score;
	private String feedback;
	
}
