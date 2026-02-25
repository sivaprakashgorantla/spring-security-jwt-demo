package com.spring.security.service;

import com.spring.security.entity.User;
import com.spring.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomeUserDetails implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
        @Override
        public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            // Implement your logic to load user details from the database or any other source
            // For example, you can use a UserRepository to fetch user details based on the username
            // and return a UserDetails object containing the user's information and authorities.
            User user = userRepository.findByUsername(username).orElseThrow(
                    ()-> new UsernameNotFoundException("User not found with username: " + username)
            ); // Replace with actual implementation
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    Collections.singletonList(
                            new SimpleGrantedAuthority(user.getRole())
                    )
            );
        }
}
