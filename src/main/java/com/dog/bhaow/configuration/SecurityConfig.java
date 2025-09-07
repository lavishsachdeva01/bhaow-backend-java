//package com.dog.bhaow.configuration;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class SecurityConfig {
//
//	 @Bean
//	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	        http.csrf().disable()
//	            .authorizeHttpRequests()
//	            .requestMatchers("/api/auth/**").permitAll() // 👈 allow register/login
//	            .anyRequest().authenticated();
//
//	        return http.build();
//	    }
//}
