package com.creator.marketplace.auth.service;

import com.creator.marketplace.auth.dto.LogInRequest;
import com.creator.marketplace.auth.dto.LogInResponse;
import com.creator.marketplace.auth.dto.RegisterRequest;
import com.creator.marketplace.auth.dto.RegisterResponse;
import com.creator.marketplace.common.enums.UserRole;
import com.creator.marketplace.common.exception.InvalidCredentialsException;
import com.creator.marketplace.common.exception.ResourceAlreadyExistException;
import com.creator.marketplace.config.JwtService;
import com.creator.marketplace.user.entity.AppUser;
import com.creator.marketplace.user.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public RegisterResponse register(RegisterRequest registerRequest) {
        //Check whether email exist
        String email = registerRequest.getEmail().trim().toLowerCase();
        if(appUserRepository.existsByEmail(email)) {
            throw new ResourceAlreadyExistException(
                    "Email is already registered"
            );
        }

        //Prevent public admin registrations
        if(registerRequest.getRole()== UserRole.ADMIN) {
            throw new IllegalArgumentException(
                    "Admin registration is not allowed"
            );
        }

        //create user
        AppUser user = new AppUser();
        user.setEmail(email);
        user.setName(registerRequest.getName().trim());

        //Encrypt password
        user.setPassword(
                passwordEncoder.encode(registerRequest.getPassword())
        );

        user.setRole(registerRequest.getRole());
        user.setVarified(false);

        //Save user in db and return response
        AppUser savedUser = appUserRepository.save(user);
        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                "Registration successful"
        );

    }

    public LogInResponse logIn(LogInRequest loginRequest) {
        String email = loginRequest
                .getEmail().trim().toLowerCase();

        //find user in db
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                     new InvalidCredentialsException(
                            "Invalid email or password"
                    )
                );

        //Verify password
        boolean isPasswordMatched = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());

        if(!isPasswordMatched) {
            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        //Generate JWT
        String token = jwtService.generateToken(user.getEmail(),user.getRole().name());

        return new LogInResponse(
                token,
                86400L,
                user.getId(),
                user.getEmail(),
                user.getRole()
        );
    }
}
