package com.creator.marketplace.auth.controller;


import com.creator.marketplace.auth.dto.LogInRequest;
import com.creator.marketplace.auth.dto.LogInResponse;
import com.creator.marketplace.auth.dto.RegisterRequest;
import com.creator.marketplace.auth.dto.RegisterResponse;
import com.creator.marketplace.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        RegisterResponse registerResponse =
                authService.register(registerRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LogInResponse> login(@Valid @RequestBody LogInRequest logInRequest) {
        LogInResponse logInResponse =
                authService.logIn(logInRequest);
        return ResponseEntity
                .ok(logInResponse);
    }
}
