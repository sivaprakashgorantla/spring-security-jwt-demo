package com.spring.security.loader;

import com.spring.security.entity.User;
import com.spring.security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class UserLoader {

    @Bean
    public CommandLineRunner loadData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Create and save some users
            User user1 = new User();
            user1.setUsername("rahul");
            user1.setPassword(passwordEncoder.encode("rahul123"));
            user1.setRole("ROLE_USER");
            User user2 = new User();
            user2.setUsername("siva");
            user2.setPassword(passwordEncoder.encode("siva123"));
            user2.setRole("ROLE_ADMIN");

            userRepository.save(user1);
            userRepository.save(user2);
        };
    }
}
