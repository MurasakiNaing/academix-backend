package com.academix.lms.model.dto.teacher.input;

import java.util.List;

import lombok.Data;

@Data
public class AddExamResultsForm {

	private long examId;
	
	List<StudentExamResult> results;
	
}
