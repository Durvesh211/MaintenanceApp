package com.durvesh.maintenanceapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	public InMemoryUserDetailsManager userDetailsService() {
		UserDetails user = User.withDefaultPasswordEncoder().username("admin").password("password").roles("Admin").build();
		return new InMemoryUserDetailsManager(user);
	}
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth
				.anyRequest().permitAll()
				);
		return http.build();
		}
	
	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
//		http
//		.csrf(csrf -> csrf.disable())
//		.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//		.authorizeHttpRequests(auth -> auth
//				.requestMatchers("/api/auth/**").permitAll()
//				.anyRequest().authenticated()
//				);
//		return http.build();
//		}
}


