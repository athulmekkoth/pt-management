package com.example.authservice.controller;

import com.example.authservice.dto.LoginRequestDTO;
import com.example.authservice.dto.LoginResponseDTO;
import com.example.authservice.services.authService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class AuthController {
    private final authService authService;

    public AuthController(authService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Gemerate token on use login")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        Optional<String> tokenGen = authService.authenticate(loginRequestDTO);

    if(tokenGen.isEmpty()){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    String token = tokenGen.get();
    return ResponseEntity.ok(new LoginResponseDTO(token));
    }


}
