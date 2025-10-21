package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDate;

public record ClassworkDto(
		String name,
		LocalDate date
		) {

}
