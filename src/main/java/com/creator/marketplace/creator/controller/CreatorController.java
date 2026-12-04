package com.creator.marketplace.creator.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/creator")
public class CreatorController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('CREATOR')")
    public String creatorDashboard() {
        return "Welcome to creator dashboard";
    }


}
