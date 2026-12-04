package com.creator.marketplace.creator.dto;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreatorUpdateProfileRequest {

        @Size(max = 1000)
        private String bio;

        @Size(max = 100)
        private String niche;

        @Size(max = 100)
        private String location;

        @PositiveOrZero
        private Long followers;

        @DecimalMin("0.0")
        @DecimalMax("100.0")
        private BigDecimal engagementRate;

        @DecimalMin("0.0")
        private BigDecimal basePrice;

}
