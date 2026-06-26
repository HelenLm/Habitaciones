package com.ipn.mx.reservaciones7cm3.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                                // ¡PASE LIBRE TOTAL PARA TOMAR LAS CAPTURAS!
                                .anyRequest().permitAll()

                        /* REGLAS ORIGINALES COMENTADAS TEMPORALMENTE
                        //1. Permitir acceso libre a Swagger para documentación
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        //2. Restricciones de Cuartos
                        .requestMatchers(HttpMethod.GET, "/api/v1/cuartos/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.POST, "/api/v1/cuartos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/cuartos/**").hasRole("ADMIN")

                        //3. Restricciones de Reservaciones
                        .requestMatchers(HttpMethod.POST, "/api/v1/reservaciones/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/reservaciones/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/reservaciones/**").hasRole("ADMIN")
                        */
                )
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("ipn2026"))
                .roles("ADMIN")
                .build();

        UserDetails alumno = User.builder()
                .username("alumno")
                .password(passwordEncoder().encode("escom2026"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, alumno);
    }
}