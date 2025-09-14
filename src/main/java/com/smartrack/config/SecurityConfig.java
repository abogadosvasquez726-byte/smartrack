package com.smartrack.smarttrack.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  // Deshabilita CSRF
            .authorizeHttpRequests()
            .anyRequest().permitAll() // Permite todas las rutas sin autenticación
            .and()
            .formLogin().disable(); // Deshabilita el login de Spring Security

        return http.build();
    }
}
