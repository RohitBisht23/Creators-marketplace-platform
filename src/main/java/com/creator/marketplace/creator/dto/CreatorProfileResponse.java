package com.creator.marketplace.creator.dto;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreatorProfileResponse {
    private Long id;

    private Long userId;

    private String bio;

    private String niche;

    private String location;

    private String instagramUrl;

    private String youtubeUrl;

    private Long followers;

    private BigDecimal engagementRate;

    private BigDecimal basePrice;


}
