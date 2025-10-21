package com.academix.lms.controller.teacher;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.exception.AppBusinessException;
import com.academix.lms.model.shared.dto.TimetableDto;
import com.academix.lms.service.TeacherService;
import com.academix.lms.service.TimetableService;

import lombok.RequiredArgsConstructor;

@RestController("teacherTimetableController")
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/timetable")
public class TimetableController {

	private final TeacherService teacherService;
	private final TimetableService timetableService;
	
	@GetMapping("{teacherId}")
	ResponseEntity<TimetableDto> getTimetable(@PathVariable Long teacherId) {
		var email = SecurityContextHolder.getContext().getAuthentication().getName();
		if(teacherService.findTeacherIdByEmail(email) != teacherId) {
			throw new AppBusinessException("Not authorized.");
		}
		
		return ResponseEntity.ok(timetableService.getTeacherTimetable(teacherId));
	}
}
