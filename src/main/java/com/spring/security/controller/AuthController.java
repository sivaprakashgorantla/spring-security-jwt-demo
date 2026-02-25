package com.spring.security.controller;

import com.spring.security.entity.AuthReuest;
import com.spring.security.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/authentication")

    public String generateTocken(@RequestBody AuthReuest authReuest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authReuest.getUsername(), authReuest.getPassword())
            );
            return jwtUtil.generateToken(authReuest.getUsername());
        } catch (Exception e) {
            System.out.println("Eception e : " + e.getMessage());
            return e.getMessage();
        }

    }
}
