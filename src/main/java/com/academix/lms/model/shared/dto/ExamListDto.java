package com.academix.lms.model.shared.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record ExamListDto(long id, String name, String subjectCode, String subjectName, String gradeName, LocalDate date, LocalTime startTime) {

}
