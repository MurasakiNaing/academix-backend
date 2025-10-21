package com.academix.lms.model.entity;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
public class Timetable {

	@Id
	private long id;

	private String name;
	
	@OneToOne
	@MapsId
	@JoinColumn(name = "id")
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	private SchoolClass schoolClass;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime startTime;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime endTime;
	
	@JsonFormat(pattern = "HH:mm")
	private LocalTime breakTimeStart;

	@JsonFormat(pattern = "HH:mm")
	private LocalTime breakTimeEnd;
	
}
