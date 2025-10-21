package com.academix.lms.service;

import java.util.List;
import java.util.Map;

import com.academix.lms.model.dto.admin.input.AddSubjectForm;
import com.academix.lms.model.dto.admin.output.AddSubjectMetadata;
import com.academix.lms.model.dto.admin.output.SubjectListDto;
import com.academix.lms.model.dto.admin.output.SubjectMetadataDto;
import com.academix.lms.model.entity.Subject;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.model.shared.dto.SubjectDto;

public interface SubjectService {
	
	Subject findBySubjectCode(String code);
	
	SubjectDto findSubjectDtoByCode(String code);
	
	PaginationResponse<SubjectListDto> getAllSubjects(int pageNo, int pageSize);
	
	List<SubjectDto> getSubjectsByGradeAndCurriculum(int gradeId, int curriculumId);
	
	List<SubjectDto> getSubjectsByCurriculum(int id);
	
	List<SubjectDto> getSubjectsByClass(long id);
	
	PaginationResponse<SubjectListDto> getSubjectListByCurriculum(int pageNo, int pageSize, int id);
	
	List<SubjectDto> getSubjectMetadataForAddExam(int gradeId, int curriculumId);
	
	AddSubjectMetadata getAddSubjectMetadata();
	
	Map<String, Map<String, List<SubjectMetadataDto>>> getTeacherRegistrationSubjectMetadata();
	
	void addSubject(AddSubjectForm form);

	void removeSubject(String code);
	
}
