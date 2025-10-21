package com.academix.lms.service;

import java.time.LocalDate;
import java.util.List;

import com.academix.lms.model.dto.admin.input.AddExamForm;
import com.academix.lms.model.dto.admin.output.AddExamMetadata;
import com.academix.lms.model.dto.admin.output.AdminExamDetailsDto;
import com.academix.lms.model.dto.teacher.output.ExamBriefDto;
import com.academix.lms.model.shared.dto.ExamDetailsDto;
import com.academix.lms.model.shared.dto.ExamListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;

public interface ExamService {

	void addExam(AddExamForm form);

	PaginationResponse<ExamListDto> getExamList(int pageNo, int pageSize, Integer gradeId, Integer curriculumId,
			Integer academicYearId, String subjectId, LocalDate from, LocalDate to, boolean stauts);

	AddExamMetadata getAddExamMeta();
	
	List<ExamListDto> getExamsByClassId(long id);
	
	List<ExamListDto> getExamsByClassAndSubject(long classId, String subject);
	
	List<ExamBriefDto> findByClassAndSubject(long classId, String subjectCode);
	
	AdminExamDetailsDto getExamDetails(long id);
	
	ExamDetailsDto getTeacherExamDetails(long examId, String subjectCode);
}
