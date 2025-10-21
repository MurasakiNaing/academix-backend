package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.teacher.input.AddResourceForm;
import com.academix.lms.model.dto.teacher.output.ResourcePreviewDto;
import com.academix.lms.model.entity.Resource;
import com.academix.lms.model.repo.ResourceRepository;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TopicRepository;
import com.academix.lms.service.ResourceService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ResourceServiceImpl extends MaterialUtils implements ResourceService {

	private final ResourceRepository resourceRepo;
	private final SubjectRepository subjectRepo;
	private final SchoolClassRepository schoolClassRepo;
	private final TopicRepository topicRepo;

	@Override
	@Transactional
	public void addResource(AddResourceForm form, List<MultipartFile> files) {
		// Resource entity creation
		var resource = new Resource();
		List<String> fileUrls = new ArrayList<String>();

		if (form.getId() != null) {
			resource.setId(form.getId());
			var existingFiles = resourceRepo.findFileUrlsById(form.getId());
			fileUrls = updateFiles(existingFiles, files, form.getUploadType(), fileUrls);
		} else {
	        fileUrls = fileUtils.processFileUrls(files, form.getUploadType());
	    }

		resource.setTitle(form.getTitle());
		resource.setDescription(form.getDescription());
		resource.setLinkUrls(form.getLinkUrls());
		resource.setPostedDate(LocalDate.now());

		// Get and Set subject
		var subject = subjectRepo.findById(form.getSubjectCode())
				.orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
		resource.setSubject(subject);
		// Get and Set class
		var schoolClass = schoolClassRepo.findById(form.getSchoolClassId())
				.orElseThrow(() -> new ResourceNotFoundException("Classroom does not exists."));
		resource.setSchoolClass(schoolClass);
		// Set topic if exits
		if (form.getTopicId() != null) {
			var topic = topicRepo.findById(form.getTopicId())
					.orElseThrow(() -> new ResourceNotFoundException("Topic does not exists."));
			resource.setTopic(topic);
		}
		
		resource.setFileUrls(fileUrls);
		resourceRepo.save(resource);
	}

	@Override
	public List<ResourcePreviewDto> getResourcePreview(long classId, String subjectCode) {
		return resourceRepo.getResourcePreviewForSubject(classId, subjectCode);
	}

}
