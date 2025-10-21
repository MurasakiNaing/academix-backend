package com.academix.lms.model.dto.admin.input;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTimetableForm {

	private long id;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime startTime;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime endTime;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime breakTimeStart;

	@JsonFormat(pattern = "HH:mm")
	private LocalTime breakTimeEnd;
}
