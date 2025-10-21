package com.academix.lms.model.dto.admin.input;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddExamForm {

	private String name;
	private String subjectCode;
	private int academicYearId;
	private int gradeId;
	private LocalDate date;
	private LocalTime startTime;
	private int duration;
	
}
