package com.academix.lms.model.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.admin.output.TeacherListDto;
import com.academix.lms.model.entity.Teacher;

public interface TeacherRepoistory extends JpaRepository<Teacher, Long> {

	@Query("SELECT t.profileImage FROM Teacher t where id = :id")
	String getProfileImageById(long id);
	
	Page<TeacherListDto> findTeacherListBySubjects_Code(String subjectCode, Pageable pageable);
	
	List<Teacher> findBySubjects_Code(String code);
	
	Optional<Teacher> findByEmail(String email);
	
	boolean existsBySubjects_Code(String code);
}
