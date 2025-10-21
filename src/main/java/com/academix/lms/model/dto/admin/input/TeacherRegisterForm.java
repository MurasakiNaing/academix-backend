package com.academix.lms.model.dto.admin.input;

import java.time.LocalDate;
import java.util.List;

import com.academix.lms.model.entity.Teacher;

import lombok.Data;

@Data
public class TeacherRegisterForm {
	
	private String name;
	private LocalDate dob;
	private String email;
	private String phone;
	
	private List<String> subjectCodes;
	
	public Teacher toTeacher() {
		var teacher = new Teacher();
		teacher.setName(name);
		teacher.setDob(dob);
		teacher.setEmail(email);
		teacher.setPhone(phone);
		return teacher;
	}
}
