package com.creator.marketplace.creator.dto;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateCreatorProfileRequest {

    @NotBlank(message = "Bio is required")
    @Size(min = 15, message = "Bio cannot exceed 1000 characters")
    private String bio;

    @Size(min = 3, message = "Niche cannot exceed 1000 characters")
    private String niche;

    @Size(max = 100)
    private String location;

    @Size(max = 100)
    private String instagramUrl;

    @Size(max = 100)
    private String youtubeUrl;

    @PositiveOrZero(message = "Followers cannot be negative")
    private Long followers;

    @DecimalMin(value = "0.0", message = "Engagement rate cannot be negative")
    @DecimalMax(value = "100.0", message = "Engagement rate cannot exceed 100")
    private BigDecimal engagementRate;

    @DecimalMin(value = "0.0", message = "Base price cannot be negative")
    private BigDecimal basePrice;
}
