package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.teacher.input.AddAssignmentForm;
import com.academix.lms.model.entity.Assignment;
import com.academix.lms.model.repo.AssignmentRepository;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TopicRepository;
import com.academix.lms.service.AssignmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AssignmentServiceImpl extends MaterialUtils implements AssignmentService {

	private final AssignmentRepository assignmentRepo;
	private final SubjectRepository subjectRepo;
	private final SchoolClassRepository schoolClassRepo;
	private final TopicRepository topicRepo;
	
	@Override
	@Transactional
	public void addAssignment(AddAssignmentForm form, List<MultipartFile> files) {
		var assignment = new Assignment();
		List<String> fileUrls = new ArrayList<String>();
		
		if(form.getId() != null) {
			assignment.setId(form.getId());
			var existingFiles = assignmentRepo.findFileUrlsById(form.getId());
			fileUrls = updateFiles(existingFiles, files, form.getUploadType(), fileUrls);
		} else {
	        fileUrls = fileUtils.processFileUrls(files, form.getUploadType());
	    }
		
		assignment.setTitle(form.getTitle());
		assignment.setDescription(form.getDescription());
		assignment.setPostedDate(LocalDate.now());
		assignment.setLinkUrls(form.getLinkUrls());
		assignment.setPoints(form.getPoints());
		assignment.setDeadline(form.getDeadline());
		
		// Get and Set subject
		var subject = subjectRepo.findById(form.getSubjectCode()).orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
		assignment.setSubject(subject);
		// Get and Set class
		var schoolClass = schoolClassRepo.findById(form.getSchoolClassId()).orElseThrow(() -> new ResourceNotFoundException("Classroom does not exists."));
		assignment.setSchoolClass(schoolClass);
		// Set topic if exist
		if (form.getTopicId() != null) {
			var topic = topicRepo.findById(form.getTopicId())
					.orElseThrow(() -> new ResourceNotFoundException("Topic does not exists."));
			assignment.setTopic(topic);
		}
		
		assignment.setFileUrls(fileUrls);
		
		assignmentRepo.save(assignment);
	}

}
