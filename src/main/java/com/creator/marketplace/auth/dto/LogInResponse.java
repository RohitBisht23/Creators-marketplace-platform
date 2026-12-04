package com.creator.marketplace.auth.dto;

import com.creator.marketplace.common.enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogInResponse {

    private String accessToken;
    private String tokenType;
    private long expiresIn;
    private Long userId;
    private String email;
    private UserRole role;

    public LogInResponse(
            String accessToken,
            Long expiresIn,
            Long userId,
            String email,
            UserRole role
    ) {
        this.accessToken = accessToken;
        this.email = email;
        this.userId = userId;
        this.expiresIn = expiresIn;
        this.role = role;
    }
}
