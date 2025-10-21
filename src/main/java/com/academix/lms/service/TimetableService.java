package com.academix.lms.service;

import com.academix.lms.model.dto.admin.input.CreateTimetableForm;
import com.academix.lms.model.shared.dto.TimetableDto;

public interface TimetableService {

	TimetableDto getTimetable(long id);
	
	TimetableDto getTeacherTimetable(long teacherId);
	
	TimetableDto getStudentTimetable(long enrollmentId);
	
	void createTimetable(CreateTimetableForm form);
	
}
