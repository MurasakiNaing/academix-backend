package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.admin.output.SubjectListDto;
import com.academix.lms.model.dto.admin.output.TeacherRegisterSubjectMetadata;
import com.academix.lms.model.entity.Subject;
import com.academix.lms.model.shared.dto.SubjectDto;

public interface SubjectRepository extends JpaRepository<Subject, String> {

	@Query("SELECT s. code as code, s.name as name FROM Subject s where s.code = :code")
	SubjectDto findBySubjectCode(String code);
	
	List<SubjectDto> findSubjectDtoByCurriculumIdAndIsRemovedFalse(int id);
	
	@Query("""
		    SELECT s.code as code, s.name as name, g.name as grade, c.name as curriculum FROM Subject s
		    JOIN s.grade g
		    JOIN s.curriculum c
		    WHERE s.isRemoved = false
		    """)
	List<TeacherRegisterSubjectMetadata> findAllSubjectDto();
	
	Page<SubjectListDto> findSubjectListByCurriculumIdAndIsRemovedFalse(int id, Pageable pageable);

	@Query(
		value = "SELECT new com.academix.lms.model.dto.admin.output.SubjectListDto(s.code,s.name,c.name) from Subject s join s.curriculum c WHERE s.isRemoved = false",
		countQuery = "SELECT count(s) from Subject s"
	)
	Page<SubjectListDto> getAllSubjectList(Pageable pageable);

	List<SubjectDto> findSubjectDtoByGradeIdAndCurriculumId(int grade, int curriculum);
	
}
