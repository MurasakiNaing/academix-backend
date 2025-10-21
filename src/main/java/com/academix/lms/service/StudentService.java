package com.academix.lms.service;

import com.academix.lms.model.dto.admin.input.StudentRegisterForm;
import com.academix.lms.model.dto.admin.output.StudentDetailsDto;
import com.academix.lms.model.dto.admin.output.StudentListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;

public interface StudentService {
	
	StudentDetailsDto findById(long id);
	
	String getProfileImageById(long id);

	void registerStudent(StudentRegisterForm form);
	
	PaginationResponse<StudentListDto> getAllStudents(int pageNo, int pageSize);
}
