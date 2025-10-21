package com.academix.lms.model.dto.student.output;

import java.time.DayOfWeek;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public record ClassScheduleDto(
		DayOfWeek day,
		@JsonFormat(pattern = "HH:mm")
		LocalTime startTime,
		@JsonFormat(pattern = "HH:mm")
		LocalTime endTime
		) {

}
