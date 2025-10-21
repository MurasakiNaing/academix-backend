package com.academix.lms.model.dto.admin.output;

import com.academix.lms.model.dto.teacher.output.TimetableClassInfo;

public record TimetablePeriodDto(
		TimetableSubjectDto subject,
		TeacherDtoTimetable teacher,
		TimetableClassInfo classInfo,
		String startTime,
		String endTime,
		String day
		) {

}
