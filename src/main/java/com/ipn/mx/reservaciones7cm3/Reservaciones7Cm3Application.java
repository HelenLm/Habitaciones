package com.ipn.mx.reservaciones7cm3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Reservaciones7Cm3Application {

    public static void main(String[] args) {
        SpringApplication.run(Reservaciones7Cm3Application.class, args);
    }

    @Bean
    CommandLineRunner init(PasswordEncoder encoder) {
        return args -> {
            System.out.println("Clave = admin -> " + encoder.encode("admin"));
            System.out.println("Clave = limitado -> " + encoder.encode("limitado"));
            System.out.println("Clave = ezja -> " + encoder.encode("ezja"));
            System.out.println("Clave = escom2026 -> " + encoder.encode("escom2026"));
            System.out.println("Clave = ipn2026 -> " + encoder.encode("ipn2026"));
        };
    }
}