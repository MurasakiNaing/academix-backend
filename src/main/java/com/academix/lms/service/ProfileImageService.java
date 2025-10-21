package com.academix.lms.service;

import java.io.IOException;

import org.springframework.core.io.Resource;

public interface ProfileImageService {

	Resource getProfileImage(String role, long id) throws IOException;
	
}
