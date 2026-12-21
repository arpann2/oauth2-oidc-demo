package com.example.oauth2_oidc_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/error").permitAll() // Allow anyone to see the login page
                        .anyRequest().authenticated()                    // Protect /profile and everything else
                )
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login")                             // Use our custom login page
                        .defaultSuccessUrl("/profile", true)             // Always go to /profile after login
                );

        return http.build();
    }
}