package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.AddClassForm;
import com.academix.lms.model.dto.admin.output.AddAcademicYearMetadata;
import com.academix.lms.model.dto.admin.output.SchoolClassInfoDto;
import com.academix.lms.model.dto.admin.output.SchoolClassListDto;
import com.academix.lms.model.dto.admin.output.StudentRegisterClassMetadataDto;
import com.academix.lms.model.dto.student.output.StudentClassDetailsDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;

public interface SchoolClassService {

	PaginationResponse<SchoolClassListDto> getClassList(int pageNo, int pageSize, Integer academicYearId,  Integer gradeId, Integer curriculumId, Boolean isCurrent);

	List<StudentRegisterClassMetadataDto> findClassByAcademicYearAndId(int academicYearId, int gradeId, int curriculumId);

	SchoolClassInfoDto getClassDetails(long id);
	
	void addClass(AddClassForm form);
	
	void deleteClass(long id);
	
	void changeStatus(long id, boolean status);
	
	AddAcademicYearMetadata getMetadata();
	
	TeacherClassDetailsDto getTeacherClassDetails(long classId, long teacherId, String subjectCode);
	
	List<TeacherClassListDto> getClassListByTeacher(long teacherId, boolean isCurrent, String curriculum);
	
	StudentClassDetailsDto getStudentClassDetails(String subjectCode, long classId);
}
