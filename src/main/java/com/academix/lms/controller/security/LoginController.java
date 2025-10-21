package com.academix.lms.controller.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.auth.JwtUtil;
import com.academix.lms.controller.response.AuthenticationResponse;
import com.academix.lms.model.shared.dto.LoginForm;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class LoginController {

	private final UserDetailsService userDetailsService;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	
	
	@PostMapping("/login")
	public ResponseEntity<AuthenticationResponse> login(@RequestBody LoginForm form) {
		UserDetails user = userDetailsService.loadUserByUsername(form.username());
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(form.username(), form.password()));
		var token = jwtUtil.generateToken(user);
		var response = new AuthenticationResponse(token);
		return ResponseEntity.ok(response);
	}
	
}
