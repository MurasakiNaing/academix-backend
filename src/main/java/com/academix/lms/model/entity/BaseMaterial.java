package com.academix.lms.model.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

@Data
@MappedSuperclass
public class BaseMaterial {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne
	private Topic topic;

	@ManyToOne(optional = false)
	private SchoolClass schoolClass;

	@ManyToOne(optional = false)
	private Subject subject;

	@Column(nullable = false)
	private String title;

	private String description;

	@ElementCollection
	private List<String> fileUrls;
	
	@ElementCollection
	private List<String> linkUrls;
	
	private LocalDate postedDate;
}
