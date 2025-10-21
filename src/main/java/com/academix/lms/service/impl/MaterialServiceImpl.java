package com.academix.lms.service.impl;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.teacher.output.AssignmentTopicDto;
import com.academix.lms.model.dto.teacher.output.MaterialDetailsDto;
import com.academix.lms.model.dto.teacher.output.ResourceTopicDto;
import com.academix.lms.model.dto.teacher.output.TopicDtoInter;
import com.academix.lms.model.dto.teacher.output.TopicGroupDto;
import com.academix.lms.model.repo.AssignmentRepository;
import com.academix.lms.model.repo.AssignmentSubmissionRepository;
import com.academix.lms.model.repo.ResourceRepository;
import com.academix.lms.model.repo.TopicRepository;
import com.academix.lms.model.shared.dto.MaterialPreviewDto;
import com.academix.lms.service.MaterialService;
import com.academix.lms.utils.FileUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MaterialServiceImpl implements MaterialService {

	private final AssignmentRepository assignmentRepo;
	private final ResourceRepository resourceRepo;
	private final TopicRepository topicRepo;
	private final FileUtils fileUtils;
	private final AssignmentSubmissionRepository submissionRepo;

	@Override
	public List<TopicGroupDto> getMaterialsGroupedByTopicSorted(long classId, String subjectCode, Long topicId) {
		if (topicId != null) {
			return List.of(getMaterialsByTopicId(topicId));
		}
		Map<TopicDtoInter, List<MaterialPreviewDto>> grouped = new HashMap<>();

		for (ResourceTopicDto r : resourceRepo.findBySchoolClassIdAndSubjectCode(classId, subjectCode)) {
			var topic = r.getTopic();
			var dto = new MaterialPreviewDto(r.getId(), r.getTitle(), "resource", topic != null ? topic.getId() : 0,
					r.getPostedDate(), null);
			grouped.computeIfAbsent(topic, k -> new ArrayList<>()).add(dto);
		}

		for (AssignmentTopicDto a : assignmentRepo.findBySchoolClassIdAndSubjectCode(classId, subjectCode)) {
			var topic = a.getTopic();
			var dto = new MaterialPreviewDto(a.getId(), a.getTitle(), "assignment", topic != null ? topic.getId() : 0,
					a.getPostedDate(), a.getDeadline());
			grouped.computeIfAbsent(topic, k -> new ArrayList<>()).add(dto);
		}

		return grouped.entrySet().stream().map(entry -> {
			var topic = entry.getKey();
			List<MaterialPreviewDto> sortedList = entry.getValue().stream().sorted((a, b) -> {
				LocalDate dateA = a.postedDate();
				LocalDate dateB = b.postedDate();
				return dateB.compareTo(dateA);
			}).toList();
			return new TopicGroupDto(topic != null ? topic.getId() : 0, topic != null ? topic.getName() : "No Topic",
					sortedList);
		}).toList();
	}

	private TopicGroupDto getMaterialsByTopicId(long topicId) {
		List<MaterialPreviewDto> materialList = new ArrayList<>();
		var topicEntity = topicRepo.findById(topicId)
				.orElseThrow(() -> new ResourceNotFoundException("Topic does not exists."));
		for (ResourceTopicDto r : resourceRepo.findDtoByTopicId(topicId)) {
			var topic = r.getTopic();
			var dto = new MaterialPreviewDto(r.getId(), r.getTitle(), "resource", topic != null ? topic.getId() : 0,
					r.getPostedDate(), null);
			materialList.add(dto);
		}
		for (AssignmentTopicDto a : assignmentRepo.findByTopicId(topicId)) {
			var topic = a.getTopic();
			var dto = new MaterialPreviewDto(a.getId(), a.getTitle(), "assignment", topic != null ? topic.getId() : 0,
					a.getPostedDate(), a.getDeadline());
			materialList.add(dto);
		}

		TopicGroupDto topicGroup = new TopicGroupDto(topicId, topicEntity.getName(), materialList);
		return topicGroup;
	}

	@Override
	@Transactional
	public void delteMaterial(String type, long id) {
		List<String> filesUrl = null;
		if (type.equals("assignment")) {
			var assignment = assignmentRepo.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Assignment does not exist."));
			filesUrl = assignment.getFileUrls();
			assignmentRepo.delete(assignment);
		} else if (type.equals("resource")) {
			var resource = resourceRepo.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Resource does not exist."));
			filesUrl = resource.getFileUrls();
			resourceRepo.delete(resource);
		}

		if (filesUrl != null) {
			for (var fileUrl : filesUrl) {
				Path filePath = Paths.get(fileUrl);
				try {
					fileUtils.deleteFile(filePath);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public Resource getFile(String fileUrl) {
		Path filePath = Paths.get(fileUrl);
		try {
			Resource resource = new UrlResource(filePath.toUri());
			if (!resource.exists()) {
				throw new ResourceNotFoundException("File does not exist.");
			}
			return resource;
		} catch (MalformedURLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public MaterialDetailsDto getMaterialDetails(String type, long materialId) {
		if (type.equals("assignment")) {
			var assignment = assignmentRepo.findById(materialId)
					.orElseThrow(() -> new ResourceNotFoundException("Assignment not found."));

			var topic = assignment.getTopic();
			var roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities();
			Boolean isGraded = null;
			if(roles.stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_STUDENT"))) {
				var email = SecurityContextHolder.getContext().getAuthentication().getName();
				var status = submissionRepo.isSubmissionGraded(materialId, email);
				if(status == null || status == false) {
					isGraded = false;
				} else {
					isGraded = true;
				}
			}

			return new MaterialDetailsDto(assignment.getId(), assignment.getTitle(), "assignment",
					topic != null ? assignment.getTopic().getId() : null,
					assignment.getTopic() != null ? topic.getName() : "No Topic", assignment.getDescription(),
					assignment.getPostedDate(), assignment.getDeadline(), assignment.getFileUrls(),
					assignment.getLinkUrls(), assignment.getPoints(), isGraded);
		} else if (type.equals("resource")) {
			var resource = resourceRepo.findById(materialId)
					.orElseThrow(() -> new ResourceNotFoundException("Resource not found."));

			var topic = resource.getTopic();

			return new MaterialDetailsDto(resource.getId(), resource.getTitle(), "resource",
					topic != null ? topic.getId() : null, topic != null ? topic.getName() : "No Topic",
					resource.getDescription(), resource.getPostedDate(), null, resource.getFileUrls(),
					resource.getLinkUrls(), null, null);
		}
		return null;
	}

}
