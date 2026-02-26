package com.my.fileservice.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "api-key-service")
@Component
public interface ApiKeyClient {

    @GetMapping("/api/v1/keys/validate")
    ResponseEntity<Void> validate(@RequestHeader("X-API-KEY") String apiKey);
}