package com.academix.lms.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class AssignmentSubmission {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne
	private Assignment assignment;
	
	@ManyToOne
	private Enrollment enrollment;
	
	private Integer score;
	
	private String feedback;
	
	@ElementCollection
	private List<String> fileUrls;
	
	@ElementCollection
	private List<String> linkUrls;
	
	private LocalDateTime submittedTime;
	
	private LocalDateTime gradedTime;
	
}
