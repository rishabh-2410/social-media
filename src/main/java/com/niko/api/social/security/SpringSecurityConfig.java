package com.niko.api.social.security;

import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		
		// 1. All requests must be authenticated
		http.authorizeHttpRequests(
				auth -> auth.anyRequest().authenticated()
			);
		
		// 2. If a request is not authenticated, a web page is shown
		http.httpBasic(withDefaults());
		
		
		// 3. Disable CSRF for POST, PUT, DELETE
		http.csrf(csrf -> csrf.disable());

		return http.build();
	}
}
