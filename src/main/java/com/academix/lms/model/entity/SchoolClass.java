package com.academix.lms.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "curriculum_id", "name", "grade_id", "academic_year_id" }))
public class SchoolClass {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne(optional = false)
	private Grade grade;

	@ManyToOne
	private AcademicYear academicYear;

	@ManyToOne
	private Curriculum curriculum;

	@Column(nullable = false)
	private String name;

	@OneToOne(mappedBy = "schoolClass", cascade = CascadeType.ALL)
	@PrimaryKeyJoinColumn
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	private Timetable timetable;
	
	private boolean isCurrent;
}
