package com.creator.marketplace.creator.repository;

import com.creator.marketplace.creator.entity.CreatorProfile;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CreatorProfileRepository extends JpaRepository<CreatorProfile, Long> {
    Optional<CreatorProfile> findByUserId(Long aLong);

    public CreatorProfile save(CreatorProfile creatorProfile);

    public Optional<CreatorProfile> findCreatorProfileByUserId(long userId);

    public void delete(@NonNull CreatorProfile profile);
}
