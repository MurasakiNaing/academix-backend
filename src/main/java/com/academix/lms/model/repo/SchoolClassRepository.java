package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.admin.output.StudentRegisterClassMetadataDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassListDto;
import com.academix.lms.model.dto.teacher.output.TimetableClassInfo;
import com.academix.lms.model.entity.SchoolClass;
import com.academix.lms.model.repo.custom.CustomSchoolClassRepo;

public interface SchoolClassRepository extends JpaRepository<SchoolClass, Long>, CustomSchoolClassRepo {

	List<StudentRegisterClassMetadataDto> findByAcademicYearIdAndGradeIdAndCurriculumId(int academicYearId, int gradeId,
			int curriculumId);

	@Query("SELECT new com.academix.lms.model.dto.teacher.output.TimetableClassInfo(sc.name, sc.curriculum.name, sc.academicYear.name) from SchoolClass sc where sc.id = :id")
	TimetableClassInfo findClassInfoById(long id);

	@Modifying
	@Query("UPDATE SchoolClass sc set sc.isCurrent = :status WHERE sc.id = :id")
	void changeStatus(long id, boolean status);

	List<SchoolClass> findByAcademicYearIdAndGradeId(int academicYear, int gradeId);

	@Query("""
			SELECT sc FROM SchoolClass sc
			JOIN sc.curriculum c
			JOIN Subject s on s.curriculum.id = c.id
			WHERE sc.id = :classId AND s.code = :subjectCode
			""")
	SchoolClass getTeacherClassDetails(long classId, String subjectCode);

	@Query("""
		    SELECT new com.academix.lms.model.dto.teacher.output.TeacherClassListDto(
		        sc.id,
		        sc.academicYear.name,
		        sc.name,
		        subj.code,
		        subj.name,
		        subj.curriculum.name,
		        COUNT(DISTINCT e.id)
		    )
		    FROM SchoolClass sc
		    JOIN TimetablePeriod tp ON tp.timetable.schoolClass.id = sc.id
		    JOIN Enrollment e ON e.schoolClass.id = sc.id
		    JOIN e.subjects es
		    JOIN es.subject subj
		    WHERE tp.teacher.id = :teacherId
		      AND tp.timetable.schoolClass.isCurrent = :isCurrent
		      AND (:curriculum IS NULL OR LOWER(tp.subject.curriculum.name) = LOWER(:curriculum))
		      AND tp.subject.code = subj.code
		    GROUP BY sc.id,
		             sc.academicYear.name,
		             sc.name,
		             subj.code,
		             subj.name,
		             subj.curriculum.name
		""")
	List<TeacherClassListDto> findTeacherClassList(long teacherId, boolean isCurrent, String curriculum);
	
	@Query("""
			SELECT sc FROM SchoolClass sc
			JOIN Enrollment e on e.schoolClass.id = sc.id
			WHERE e.id = :enrollmentId
			""")
	SchoolClass findByEnrollmentId(long enrollmentId);
}
