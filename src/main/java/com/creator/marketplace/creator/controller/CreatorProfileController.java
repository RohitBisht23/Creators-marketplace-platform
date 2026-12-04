package com.creator.marketplace.creator.controller;

import com.creator.marketplace.creator.dto.CreateCreatorProfileRequest;
import com.creator.marketplace.creator.dto.CreatorProfileResponse;
import com.creator.marketplace.creator.dto.CreatorUpdateProfileRequest;
import com.creator.marketplace.creator.service.CreatorProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creator")
@RequiredArgsConstructor
public class CreatorProfileController {

    private final CreatorProfileService creatorProfileService;

    @PostMapping("/createProfile")
    @PreAuthorize("hasRole('CREATOR')")
    public ResponseEntity<CreatorProfileResponse> createProfile(
            @Valid @RequestBody CreateCreatorProfileRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {

        CreatorProfileResponse response =
                creatorProfileService.createProfile(
                        userDetails.getUsername(),
                        request
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping("/profile")
    @PreAuthorize("hasRole('CREATOR')")
    public ResponseEntity<CreatorProfileResponse> getProfile(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        CreatorProfileResponse response = creatorProfileService.getProfile(userDetails.getUsername()); //username is Email here
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/updateProfile")
    @PreAuthorize("hasRole('CREATOR')")
    public ResponseEntity<CreatorProfileResponse> updateProfile(
            @Valid @RequestBody CreatorUpdateProfileRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        CreatorProfileResponse response = creatorProfileService.updateCreatorProfile(request, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    @PreAuthorize("hasRole('CREATOR')")
    public ResponseEntity<Void> deleteCreatorProfile(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        creatorProfileService.deleteCreatorProfile(userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}