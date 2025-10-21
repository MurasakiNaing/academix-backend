package com.academix.lms.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Subject {

	@Id
	private String code;
	
	@Column(nullable = false)
	private String name;
	
	@ManyToOne
	@JoinColumn(name = "curriculum_id")
	private Curriculum curriculum;
	
	@ManyToOne
	@JoinColumn(name = "grade_id")
	private Grade grade;
	
	private boolean isRemoved = false;
}
