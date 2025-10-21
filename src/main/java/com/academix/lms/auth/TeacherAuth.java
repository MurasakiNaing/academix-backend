package com.academix.lms.auth;

import org.springframework.stereotype.Component;

import com.academix.lms.model.repo.TeacherRepoistory;
import com.academix.lms.model.repo.TimetablePeriodRepository;

import lombok.RequiredArgsConstructor;

@Component("teacherAuth")
@RequiredArgsConstructor
public class TeacherAuth {

	private final TimetablePeriodRepository timetablePeriodRepo;
	private final TeacherRepoistory teacherRepo;
	
	public boolean canAccess(String username, Long classId, String subjectCode) {
		System.out.println("Pre Auth");
		var teacher = teacherRepo.findById(classId);
		if(teacher.isPresent()) {			
			return timetablePeriodRepo.isAuthorizedFor(teacher.get().getId(), classId, subjectCode);
		}
		return false;
    }
	
}
