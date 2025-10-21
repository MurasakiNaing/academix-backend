package com.academix.lms.model.dto.admin.input;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class StudentRegisterForm {

	private String name;
	private LocalDate dob;
	private String email;
	private String phone;
	private String address;
	private Long classId;
	private Integer curriculumId;
	private List<String> subjectCodes;

}
