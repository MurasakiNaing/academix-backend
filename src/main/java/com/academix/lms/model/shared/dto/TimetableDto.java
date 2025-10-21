package com.academix.lms.model.shared.dto;

import java.time.LocalTime;
import java.util.Map;

import com.academix.lms.model.dto.admin.output.TimetablePeriodDto;
import com.fasterxml.jackson.annotation.JsonFormat;

public record TimetableDto(
		Long id,
		String name,
		@JsonFormat(pattern = "HH:mm")
		LocalTime startTime,
		@JsonFormat(pattern = "HH:mm")
		LocalTime endTime,
		@JsonFormat(pattern = "HH:mm")
		LocalTime breakTimeStart,
		@JsonFormat(pattern = "HH:mm")
		LocalTime breakTimeEnd,
		Map<String, Map<String, TimetablePeriodDto>> periods
		) {

}
