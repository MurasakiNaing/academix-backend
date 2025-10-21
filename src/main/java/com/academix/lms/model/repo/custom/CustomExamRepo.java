package com.academix.lms.model.repo.custom;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.academix.lms.model.entity.Exam;

public interface CustomExamRepo {

	Page<Exam> getExamList(Integer gradeId, Integer curriculumId, Integer academicYearId, String subjectCode, LocalDate from, LocalDate to, boolean status, Pageable pageable);
	
	
}
