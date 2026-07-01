package org.gmgroups.gmgroupsv1;

import org.gmgroups.gmgroupsv1.model.Role;
import org.gmgroups.gmgroupsv1.model.User;
import org.gmgroups.gmgroupsv1.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Gmgroupsv1Application {

    public static void main(String[] args) {
        SpringApplication.run(Gmgroupsv1Application.class, args);
    }

    @Bean
    public CommandLineRunner databaseSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = User.builder()
                        .username("admin")
                        .email("admin@empireerp.com")
                        .password(passwordEncoder.encode("admin123"))
                        .role(Role.ADMIN)
                        .build();
                userRepository.save(admin);
                System.out.println("--- Seeded default system account: admin@empireerp.com / admin123 ---");
            }
        };
    }
}
