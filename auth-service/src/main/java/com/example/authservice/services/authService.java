package com.example.authservice.services;

import com.example.authservice.dto.LoginRequestDTO;
import com.example.authservice.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class authService {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;



    public authService(UserService userService, PasswordEncoder passwordEncoder
    ) {
        this.passwordEncoder = passwordEncoder;
        this.userService = userService;
    }


    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO) {
     Optional<String> token = userService.findByEmail(loginRequestDTO.getEmail())
             .filter(user1 -> passwordEncoder.match(loginRequestDTO.getPassword(),user1.getPassword()))
             .map(u -> jwtUtil.generateToken(u.getEmail(),u.getRole());

             return token;


    }

}
