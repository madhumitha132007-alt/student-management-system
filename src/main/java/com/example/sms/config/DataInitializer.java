package com.example.sms.config;

import com.example.sms.model.User;
import com.example.sms.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Creates a default admin user (username: admin, password: admin123)
    // ONLY if no users exist yet — so it won't overwrite anything on restart.
    @Bean
    public CommandLineRunner seedDefaultUser(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");
                userRepository.save(admin);
                System.out.println(">>> Default admin created -> username: admin / password: admin123");
            }
        };
    }
}
