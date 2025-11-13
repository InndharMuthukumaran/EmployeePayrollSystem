package com.payroll.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for testing purposes
            .csrf(csrf -> csrf.disable())
            // Configure URL authorization
            .authorizeHttpRequests(auth -> auth
                // Allow static resources and favicon
                .requestMatchers("/", "/index.html", "/favicon.ico", "/css/**", "/js/**").permitAll()
                // Allow all endpoints under /employees and /payrolls
                .requestMatchers("/employees/**", "/payrolls/**").permitAll()
                // Any other request requires authentication
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
