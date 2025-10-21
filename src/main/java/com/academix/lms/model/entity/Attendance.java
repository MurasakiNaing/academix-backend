package com.academix.lms.model.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Attendance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne(optional = false)
	private Enrollment enrollment;
	
	@ManyToOne(optional = false)
	private TimetablePeriod period;
	
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate date;
	
	@Column(nullable = false)
	private boolean isPresent;
	
}
