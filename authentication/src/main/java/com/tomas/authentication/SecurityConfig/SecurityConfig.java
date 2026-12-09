package com.tomas.authentication.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
@EnableWebSecurity 
public class SecurityConfig {

    @Bean 
    SecurityFilterChain securityFilter(HttpSecurity http) throws Exception{
        return http.authorizeHttpRequests(rules -> rules
            .requestMatchers("/api/publico").permitAll()
            .anyRequest().authenticated()
        )
        .build();
    }
}
