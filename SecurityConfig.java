package com.iplus.studentManagement.config;

public class SecurityConfig {
	import org.springframework.security.provisioning.InMemoryUserDetailsManager;
	import org.springframework.security.core.userdetails.User;
	import org.springframework.security.core.userdetails.UserDetails;

	@Bean
	public InMemoryUserDetailsManager userDetailsService() {
	    UserDetails admin = User.withUsername("admin")
	            .password(passwordEncoder().encode("admin123"))
	            .roles("ADMIN")
	            .build();

	    UserDetails user = User.withUsername("student")
	            .password(passwordEncoder().encode("student123"))
	            .roles("USER")
	            .build();

	    return new InMemoryUserDetailsManager(admin, user);
	}



