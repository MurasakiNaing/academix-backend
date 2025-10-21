package com.academix.lms.service;

import java.util.Map;

import com.academix.lms.model.dto.admin.input.UpdateTimetableForm;
import com.academix.lms.model.dto.admin.output.TimetablePeriodDto;

public interface TimetablePeriodService {

	Map<String, Map<String, TimetablePeriodDto>> findPeriodsForTimetable(long id);
	
	Map<String, Map<String, TimetablePeriodDto>> findPeriodsForTeacher(long id);
	
	Map<String, Map<String, TimetablePeriodDto>> findPeriodsForStudent(long enrollmentId);
	
	void updatePeriods(UpdateTimetableForm form);
	
}
