package com.academix.lms.model.dto.admin.input;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTimetableForm {

	private long id;
	
	private List<AddPeriodDto> periods;
	
}
