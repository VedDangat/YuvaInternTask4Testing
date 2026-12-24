package com.yuva.studentportal.config;

import com.yuva.studentportal.entity.Admin;
import com.yuva.studentportal.repository.AdminRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!adminRepository.existsByUsername("Admin")) {

                Admin admin = new Admin();

                admin.setUsername("Admin");
                admin.setPassword(
                        passwordEncoder.encode("Admin123")
                );
                admin.setFullName("System Administrator");

                adminRepository.save(admin);

                System.out.println("Admin account created successfully!");
            } else {
                System.out.println("Admin account already exists!");
            }
        };
    }
}
