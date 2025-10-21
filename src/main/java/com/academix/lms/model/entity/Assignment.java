package com.academix.lms.model.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Assignment extends BaseMaterial {
	
	private int points;
	
	@Column(nullable = false)
	private LocalDateTime deadline;
	
}
