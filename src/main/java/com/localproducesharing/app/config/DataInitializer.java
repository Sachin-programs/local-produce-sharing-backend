package com.localproducesharing.app.config;

import com.localproducesharing.app.entity.UserEntity;
import com.localproducesharing.app.entity.UserRole;
import com.localproducesharing.app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.findByEmail("admin@local.com").isEmpty()) {
                UserEntity admin = new UserEntity();
                admin.setName("Admin");
                admin.setEmail("admin@local.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setPhone("1234567890");
                admin.setRole(UserRole.ADMIN);
                admin.setCreditCoins(10_000); // bootstrap coins
                userRepository.save(admin);
            }
        };
    }
}
