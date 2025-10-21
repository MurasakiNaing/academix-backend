package com.academix.lms.model.shared.dto;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public record UpcomingPeriodDto(
		String className,
		String academicYear,
		String subject,
		String curriculum,
		@JsonFormat(pattern = "HH:mm")
		LocalTime startTime,
		@JsonFormat(pattern = "HH:mm")
		LocalTime endTime
		) {

}
