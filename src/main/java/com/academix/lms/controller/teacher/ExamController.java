package com.academix.lms.controller.teacher;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.teacher.output.TeacherExamsDetails;
import com.academix.lms.model.shared.dto.ExamListDto;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.ExamService;

import lombok.RequiredArgsConstructor;

@RestController("teacherExamController")
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/exams")
public class ExamController {

	private final ExamService examService;
	private final EnrollmentService enrollmentService;
	
	@GetMapping("{classId}/{subjectCode}")
	ResponseEntity<List<ExamListDto>> getExamsByClass(@PathVariable long classId, @PathVariable String subjectCode) {
		return ResponseEntity.ok(examService.getExamsByClassAndSubject(classId, subjectCode));
	}
	
	@PreAuthorize("@teacherAuth.canAccess(authentication.name, #classId, #subjectCode)")
	@GetMapping("{examId}/{subjectCode}/{classId}")
	ResponseEntity<TeacherExamsDetails> getExamDetails(@PathVariable Long examId, @PathVariable String subjectCode, @PathVariable long classId) {
		var examDetails = examService.getTeacherExamDetails(examId, subjectCode);
		var results = enrollmentService.getExamResults(classId, classId);
		return ResponseEntity.ok(new TeacherExamsDetails(examDetails, results));
	}
}
