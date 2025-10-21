package com.academix.lms.model.entity;

import com.academix.lms.model.entity.id.EnrollmentSubjectId;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.Data;

@Data
@Entity
public class EnrollmentSubject {

	@EmbeddedId
	private EnrollmentSubjectId id;
	
	@ManyToOne
	@MapsId("enrollmentId")
	private Enrollment enrollment;
	
	@ManyToOne
    @MapsId("subjectCode")
	private Subject subject;
	private boolean active = true;
	
}
