package com.academix.lms.service.impl;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.consts.enums.UploadType;
import com.academix.lms.utils.FileUtils;

public abstract class MaterialUtils {
	
	@Autowired
	protected FileUtils fileUtils;
	
	protected List<String> updateFiles(List<String> existingFiles, List<MultipartFile> files, UploadType uploadType,
			List<String> fileUrls) {
		if (files == null || files.isEmpty()) {
			deleteExistingFiles(existingFiles);
		} else {
			if (existingFiles != null) {
				List<String> incomingFileNames = files.stream().map(
						file -> file.getOriginalFilename().substring(0, file.getOriginalFilename().lastIndexOf('.')))
						.toList();

				List<String> filesToDelete = new ArrayList<>();

				for (String existingFile : existingFiles) {
					boolean matched = incomingFileNames.stream().anyMatch(existingFile::contains);
					if (matched) {
						fileUrls.add(existingFile);
					} else {
						filesToDelete.add(existingFile);
					}
				}

				deleteExistingFiles(filesToDelete);
			}

			fileUrls.addAll(handleFileUpdate(existingFiles, files, uploadType));
		}

		return fileUrls;
	}
	
	protected List<String> handleFileUpdate(List<String> existingFiles, List<MultipartFile> files, UploadType uploadType) {
		if (existingFiles == null) existingFiles = new ArrayList<>();

	    List<String> existingFileNames = existingFiles.stream()
	            .map(url -> url.substring(url.lastIndexOf('/') + 1))
	            .collect(Collectors.toList());

	    List<MultipartFile> newFiles = files.stream()
	            .filter(file -> !existingFileNames.contains(file.getOriginalFilename()))
	            .collect(Collectors.toList());
	    return fileUtils.processFileUrls(newFiles, uploadType);
	}

    protected void deleteExistingFiles(List<String> filesToDelete) {
    	if (filesToDelete == null)
			return;

		for (String file : filesToDelete) {
			Path filePath = Paths.get(file);
			try {
				fileUtils.deleteFile(filePath);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
    }

}
