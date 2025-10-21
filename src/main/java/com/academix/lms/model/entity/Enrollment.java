package com.academix.lms.model.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class Enrollment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne(optional = false)
	private SchoolClass schoolClass;
	
	@ManyToOne(optional = false)
	private Student student;
	
	@OneToMany(mappedBy = "enrollment", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<EnrollmentSubject> subjects;
	
//	@ManyToMany
//	@JoinTable(name = "student_subject", joinColumns = @JoinColumn(name = "enrollment_id"), inverseJoinColumns = @JoinColumn(name = "subject_code"))
//	private List<Subject> subjects;
//	
//	@PrePersist
//	@PostPersist
//	public void validateCurriculumMatch() {
//		if (subjects.stream().anyMatch(sub -> sub.getCurriculum().getId() != schoolClass.getCurriculum().getId())) {
//		    throw new IllegalStateException("Curriculum IDs do not match between subject and enrollment.");
//		}
//	}
	
}
