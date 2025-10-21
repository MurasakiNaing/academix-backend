package com.academix.lms.model.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Exam {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String name;
	
	@ManyToOne(optional = false)
	private Subject subject;

	@ManyToOne(optional = false)
	private Grade grade;

	@Column(nullable = false)
	private LocalDate date;
	
	@Column(nullable = false)
	private LocalTime startTime;
	
	@Column(nullable = false)
	private Integer duration;

	@ManyToMany
	@JoinTable(name = "exam_classes", joinColumns = @JoinColumn(name = "exam_id"), inverseJoinColumns = @JoinColumn(name = "class_id"))
	private List<SchoolClass> classes;

}
