package com.creator.marketplace.brand.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/brand")
public class BrandController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('BRAND')")
    public String brandDashboard() {
        return "Welcome to brand dashboard";
    }
}
