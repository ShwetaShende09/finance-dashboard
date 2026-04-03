package com.finance.dashboard.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth

	            // ✅ VERY IMPORTANT — Swagger access
	            .requestMatchers(
	                    "/v3/api-docs/**",
	                    "/swagger-ui/**",
	                    "/swagger-ui.html"
	            ).permitAll()

	            // APIs
	            .requestMatchers("/api/records")
	            .hasAnyRole("VIEWER","ANALYST","ADMIN")

	            .requestMatchers("/api/dashboard")
	            .hasAnyRole("ANALYST","ADMIN")

	            .requestMatchers("/api/records/**")
	            .hasRole("ADMIN")

	            .anyRequest().authenticated()
	        )
	        .httpBasic(Customizer.withDefaults());

	    return http.build();
	}
  
    // ✅ USERS WITH ROLES
    @Bean
    public UserDetailsService users() {

        UserDetails admin =
                User.withDefaultPasswordEncoder()
                        .username("admin")
                        .password("admin123")
                        .roles("ADMIN")
                        .build();

        UserDetails analyst =
                User.withDefaultPasswordEncoder()
                        .username("analyst")
                        .password("analyst123")
                        .roles("ANALYST")
                        .build();

        UserDetails viewer =
                User.withDefaultPasswordEncoder()
                        .username("viewer")
                        .password("viewer123")
                        .roles("VIEWER")
                        .build();

        return new InMemoryUserDetailsManager(admin, analyst, viewer);
    }
}