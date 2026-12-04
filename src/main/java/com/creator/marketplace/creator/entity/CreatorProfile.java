package com.creator.marketplace.creator.entity;


import com.creator.marketplace.user.entity.AppUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "creator_profiles",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "user_id")
        })
public class CreatorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn (
        name = "user_id",
        nullable = false,
            unique = true
    )
    private AppUser user;

    @Column(length = 1000)
    private String bio;

    private String niche;

    private String location;

    private String instagramUrl;

    private String youtubeUrl;

    private Long followers;

    private BigDecimal engagementRate;

    private BigDecimal basePrice;

}
