package com.academix.lms.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class AcademicYear {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false, unique = true)
	private String name;
	
	private int startYear;
	
	@Column(nullable = false)
	private int intakeMonth;
	
	@Column(nullable = false)
	private int durationInMonths;
	
	private boolean isCurrent;
	
}
