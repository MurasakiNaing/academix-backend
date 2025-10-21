package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.TeacherRegisterForm;
import com.academix.lms.model.dto.admin.output.TeacherListDto;
import com.academix.lms.model.dto.admin.output.TeacherMetadataDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.model.shared.dto.UserDashboardDto;

public interface TeacherService {
	
	String getProfileImageById(long id);
	
	List<TeacherMetadataDto> getTeachersBySubject(String code);

	void registerTeacher(TeacherRegisterForm form);
	
	PaginationResponse<TeacherListDto> getTeachers(int pageNo, int pageSize, String subjectCode);
	
	UserDashboardDto getDashboardData(String email);
	
	Long findTeacherIdByEmail(String email);
}
