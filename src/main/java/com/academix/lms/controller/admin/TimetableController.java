package com.academix.lms.controller.admin;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.admin.input.CreateTimetableForm;
import com.academix.lms.model.dto.admin.input.UpdateTimetableForm;
import com.academix.lms.model.dto.admin.output.TeacherMetadataDto;
import com.academix.lms.model.shared.dto.SubjectDto;
import com.academix.lms.model.shared.dto.TimetableDto;
import com.academix.lms.service.SubjectService;
import com.academix.lms.service.TeacherService;
import com.academix.lms.service.TimetablePeriodService;
import com.academix.lms.service.TimetableService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/timetable")
public class TimetableController {

	private final TimetableService timetableService;
	private final TimetablePeriodService timetablePeriodService;
	private final SubjectService subjectService;
	private final TeacherService teacherService;
	
	@GetMapping
	ResponseEntity<TimetableDto> getTimetable(@RequestParam long id) {
		var timetable = timetableService.getTimetable(id);
		return ResponseEntity.ok(timetable);
	}
	
	@PostMapping("/create")
	ResponseEntity<ResourceAddedResponse> createTimetable(@RequestBody CreateTimetableForm form) {
		timetableService.createTimetable(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Timetable created sucessfully."));
	}
	
	@PostMapping("/update")
	ResponseEntity<ResourceAddedResponse> updateTimetable(@RequestBody UpdateTimetableForm form) {
		timetablePeriodService.updatePeriods(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Timetable updated sucessfully."));
	}
	
	@GetMapping("/meta/subjects")
	ResponseEntity<List<SubjectDto>> getSubjectsForClass(@RequestParam long classId) {
		var subjects = subjectService.getSubjectsByClass(classId);
		return ResponseEntity.ok(subjects);
	}
	
	@GetMapping("/meta/teachers")
	ResponseEntity<List<TeacherMetadataDto>> getTeachersForSubject(@RequestParam String subjectCode) {
		var teachers = teacherService.getTeachersBySubject(subjectCode);
		return ResponseEntity.ok(teachers);
	}
	
}
