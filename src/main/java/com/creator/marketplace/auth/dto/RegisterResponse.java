package com.creator.marketplace.auth.dto;

import com.creator.marketplace.common.enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterResponse {

    private Long userId;
    private String name;
    private String email;
    private UserRole role;
    private String message;

    public RegisterResponse(
            Long userId,
            String name,
            String email,
            UserRole role,
            String message
    ) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.message = message;
    }
}
