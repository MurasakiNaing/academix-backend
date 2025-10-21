package com.academix.lms.model.dto.teacher.output;

import java.util.Map;

import com.academix.lms.model.dto.admin.output.TimetablePeriodDto;

public record TeacherTimetable(
		Map<String, Map<String, TimetablePeriodDto>> periods
		) {

}
