package com.academix.lms.model.dto.admin.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateClassStatusForm {

	private long id;
	private Boolean isCurrent;
	
}
