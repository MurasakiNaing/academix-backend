package com.academix.lms.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class ExamResult {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne(optional = false)
	private Exam exam;
	
	@ManyToOne(optional = false)
	private Enrollment enrollment;
	
	@Column(nullable = false)
	private Integer score;
	
	private String examGrade;
	
	private boolean isGraded;
	
	private String feedback;
}
