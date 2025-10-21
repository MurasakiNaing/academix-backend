package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.teacher.input.AddExamResultsForm;
import com.academix.lms.model.dto.teacher.output.StudentGradeDto;

public interface ExamResultService {

	void saveExamResults(AddExamResultsForm form);
	
	List<StudentGradeDto> getStudentsGrade(long classId, String subjectCode);
}
