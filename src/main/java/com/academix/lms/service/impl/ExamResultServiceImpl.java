package com.academix.lms.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.teacher.input.AddExamResultsForm;
import com.academix.lms.model.dto.teacher.output.ExamGradeDto;
import com.academix.lms.model.dto.teacher.output.ExamResultRowDtoBrief;
import com.academix.lms.model.dto.teacher.output.StudentGradeDto;
import com.academix.lms.model.entity.ExamResult;
import com.academix.lms.model.repo.EnrollmentRepository;
import com.academix.lms.model.repo.ExamRepository;
import com.academix.lms.model.repo.ExamResultRepository;
import com.academix.lms.service.ExamResultService;
import com.academix.lms.utils.GradingUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExamResultServiceImpl implements ExamResultService {
	
	private final ExamResultRepository examResultRepo;
	private final ExamRepository examRepo;
	private final EnrollmentRepository enrollmentRepo;
	
	@Override
	@Transactional
	public void saveExamResults(AddExamResultsForm form) {
		var exam = examRepo.findById(form.getExamId()).orElseThrow(() -> new ResourceNotFoundException("Exam not found."));
		for(var result : form.getResults()) {
			var examResult = new ExamResult();
			examResult.setExam(exam);
			var enrollment = enrollmentRepo.findById(result.getEnrollmentId()).orElseThrow(() -> new ResourceNotFoundException("Enrollment does not exists."));
			examResult.setEnrollment(enrollment);
			examResult.setScore(result.getScore());
			examResult.setExamGrade(GradingUtils.checkGrade(result.getScore()));
			examResult.setFeedback(result.getFeedback());
			if(result.getExamResultId() != null) {
				examResult.setId(result.getExamResultId());
			}
			examResultRepo.save(examResult);
		}
	}

	@Override
	public List<StudentGradeDto> getStudentsGrade(long classId, String subjectCode) {
		var studentRes = enrollmentRepo.getExamResultsForGradeTable(classId, subjectCode);
		// Grouped the results by enrollment id
		Map<Long, List<ExamResultRowDtoBrief>> grouped = studentRes.stream().collect(Collectors.groupingBy(ExamResultRowDtoBrief::enrollmentId));
		
		return grouped.entrySet().stream().map(entry -> {
			var enrollmentId = entry.getKey();
			var rows = entry.getValue();
			var studentName = rows.get(0).studentName();
			var grades = rows.stream().map(row -> new ExamGradeDto(row.examId(), row.score())).toList();
			return new StudentGradeDto(enrollmentId, studentName, grades);
		}).toList();
	}

}
