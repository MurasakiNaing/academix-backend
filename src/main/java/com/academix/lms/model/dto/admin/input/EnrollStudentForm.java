package com.academix.lms.model.dto.admin.input;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollStudentForm {

	private String email;
	private Long classId;
	private List<String> subjects;
	
}
