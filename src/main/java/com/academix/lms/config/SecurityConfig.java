package com.academix.lms.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.academix.lms.auth.CustomUserDetailsService;
import com.academix.lms.auth.JwtFilter;
import com.academix.lms.auth.JwtUtil;
import com.academix.lms.consts.enums.Role;
import com.academix.lms.model.repo.AccountRepository;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	JwtFilter jwtFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
		return new JwtFilter(jwtUtil, userDetailsService);
	}
	
	@Bean
	UserDetailsService userDetailsService(AccountRepository accountRepository) {
		return new CustomUserDetailsService(accountRepository);
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	DaoAuthenticationProvider authenticationProvider(PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		return provider;
	}
	
	@Bean
	AuthenticationManager authenticationManager(HttpSecurity http, DaoAuthenticationProvider authenticationProvider) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
		authenticationManagerBuilder.authenticationProvider(authenticationProvider);
		return authenticationManagerBuilder.build();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager, JwtFilter jwtFilter, CorsConfigurationSource corsConfigurationSource) throws Exception {
		http.csrf(c -> c.disable());
		http.authorizeHttpRequests(
				req -> {
					req.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll();
					req.requestMatchers("/images/**").permitAll();
					req.requestMatchers("/api/v1/auth/**").permitAll();
					req.requestMatchers("/api/v1/admin/**").hasRole(Role.ADMIN.name());
					req.requestMatchers("/api/v1/teacher/**").hasRole(Role.TEACHER.name());
					req.requestMatchers("/api/v1/student/**").hasRole(Role.STUDENT.name());
					req.anyRequest().authenticated();
				});
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		http.authenticationManager(authenticationManager);
		http.cors(c -> c.configurationSource(corsConfigurationSource));
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(List.of("http://localhost:4200"));
		configuration.setAllowedMethods(List.of("GET", "PUT", "POST", "DELETE", "PATCH"));
		configuration.setAllowedHeaders(List.of("*"));
		configuration.setAllowCredentials(true);
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		
		return source;
	}
}
