package com.my.apikeyservice.controller;

import com.my.apikeyservice.dto.ApiKeyResponse;
import com.my.apikeyservice.service.ApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/keys")
@RequiredArgsConstructor
public class ApiController {

    private final ApiService apiService;

    @PostMapping("/create")
    public ResponseEntity<ApiKeyResponse> createApiKey() {
        String apiKey = apiService.createApiKey();
        return ResponseEntity.ok(new ApiKeyResponse(apiKey));
    }
}