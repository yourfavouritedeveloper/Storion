package com.my.apikeyservice.controller;

import com.my.apikeyservice.dto.ApiKeyResponse;
import com.my.apikeyservice.service.ApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/validate")
    public ResponseEntity<Void> validate(@RequestHeader("X-API-KEY") String apiKey) {
        boolean valid = apiService.isValid(apiKey);
        return valid
                ? ResponseEntity.ok().build()
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}