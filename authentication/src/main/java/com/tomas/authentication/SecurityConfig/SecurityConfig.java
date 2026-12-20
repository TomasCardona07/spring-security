package com.tomas.authentication.SecurityConfig;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.tomas.authentication.MiAuthenticationProvider;

@Configuration 
@EnableWebSecurity 
public class SecurityConfig {

    @Bean 
    SecurityFilterChain securityFilter(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception{
        return http
            .authorizeHttpRequests(rules -> rules
            .requestMatchers("/api/publico").permitAll()
            .anyRequest().authenticated()
        )
        .authenticationManager(authenticationManager)
        .build();
    }

    @Bean
    AuthenticationManager authenticationManager(MiAuthenticationProvider miAuthenticationProvider){
        return new ProviderManager(List.of(miAuthenticationProvider));
    }

    
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}
