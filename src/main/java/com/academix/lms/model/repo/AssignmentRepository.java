package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.teacher.output.AssignmentTopicDto;
import com.academix.lms.model.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

	List<AssignmentTopicDto> findBySchoolClassIdAndSubjectCode(long classId, String subjectCode);
	
	List<AssignmentTopicDto> findByTopicId(long topicId);
	
	@Query("SELECT a.fileUrls FROM Assignment a WHERE a.id = :id")
	List<String> findFileUrlsById(long id);
}
