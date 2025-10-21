package com.academix.lms.controller.teacher;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.teacher.input.AddExamResultsForm;
import com.academix.lms.model.dto.teacher.output.GradeTableDto;
import com.academix.lms.service.ExamResultService;
import com.academix.lms.service.ExamService;

import lombok.RequiredArgsConstructor;

@RestController("teacherExamResultController")
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/exams/results")
public class ExamResultController {

	private final ExamResultService examResultService;
	private final ExamService examService;
	
	@PostMapping
	ResponseEntity<ResourceAddedResponse> saveExamResults(@RequestBody AddExamResultsForm form) {
		examResultService.saveExamResults(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Exam grades saved."));
	}
	
	@GetMapping("{classId}/{subjectCode}")
	ResponseEntity<GradeTableDto> getGradeTableData(@PathVariable long classId, @PathVariable String subjectCode) {
		var exams = examService.findByClassAndSubject(classId, subjectCode);
		var resultRows = examResultService.getStudentsGrade(classId, subjectCode);
		return ResponseEntity.ok(new GradeTableDto(exams, resultRows));
	}
	
}
