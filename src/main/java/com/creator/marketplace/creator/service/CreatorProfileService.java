package com.creator.marketplace.creator.service;

import com.creator.marketplace.common.exception.ProfileAlreadyExistsException;
import com.creator.marketplace.common.exception.ResourceNotFoundException;
import com.creator.marketplace.creator.dto.CreateCreatorProfileRequest;
import com.creator.marketplace.creator.dto.CreatorProfileResponse;
import com.creator.marketplace.creator.dto.CreatorUpdateProfileRequest;
import com.creator.marketplace.creator.entity.CreatorProfile;
import com.creator.marketplace.creator.repository.CreatorProfileRepository;
import com.creator.marketplace.user.entity.AppUser;
import com.creator.marketplace.user.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreatorProfileService {

    private final CreatorProfileRepository creatorProfileRepository;
    private final AppUserRepository appUserRepository;
    private final ModelMapper modelMapper;

    public CreatorProfileResponse createProfile(
            String email,
            CreateCreatorProfileRequest request
    ) {
        // 1. Find the logged-in user
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Check if profile already exists
        if (creatorProfileRepository.findByUserId(user.getId()).isPresent()) {
            throw new ProfileAlreadyExistsException("Creator profile already exist");
        }

        CreatorProfile profile = modelMapper.map(request, CreatorProfile.class);
        profile.setUser(user);

        //Save
        CreatorProfile savedProfile = creatorProfileRepository.save(profile);

        return modelMapper.map(savedProfile, CreatorProfileResponse.class);

    }


    public CreatorProfileResponse getProfile(String email) {
        //Find user
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User doest not exist with this email id.")
                        );

        //Find creator profile by userid
        CreatorProfile creatorProfile = creatorProfileRepository.findCreatorProfileByUserId(user.getId())
                .orElseThrow(() ->
                            new ResourceNotFoundException("Creator profile not found.")
                        );

        return modelMapper.map(creatorProfile, CreatorProfileResponse.class);
    }


    public CreatorProfileResponse updateCreatorProfile(CreatorUpdateProfileRequest request, String email) {
        //Check user exist
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                            new ResourceNotFoundException("Creator does not exist.")
                        );

        CreatorProfile existingProfile = creatorProfileRepository.findCreatorProfileByUserId(user.getId())
                .orElseThrow(() ->
                            new ResourceNotFoundException("Creator does not exist.")
                        );

        modelMapper.map(request, existingProfile);
        existingProfile.setUser(user);

        //saved updated one
        CreatorProfile savedProfileAfterChanges = creatorProfileRepository.save(existingProfile);

        return modelMapper.map(savedProfileAfterChanges, CreatorProfileResponse.class);

    }

    public void deleteCreatorProfile(String email) {
        //Find logged-in user
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                            new ResourceNotFoundException("Creator does not exist.")
                        );

        //Find creator profile
        CreatorProfile creatorProfile = creatorProfileRepository.findCreatorProfileByUserId(user.getId())
                .orElseThrow(() ->
                            new ResourceNotFoundException("Creator does not exist.")
                        );

        //Delete creator profile not app user profile
        creatorProfileRepository.delete(creatorProfile);
    }

}
