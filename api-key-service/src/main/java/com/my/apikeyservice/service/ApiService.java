package com.my.apikeyservice.service;

import com.my.apikeyservice.dao.entity.ApiKeyEntity;
import com.my.apikeyservice.dao.repository.ApiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiService {

    private final ApiRepository apiRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String createApiKey() {
        byte[] randomBytes = new byte[32];
        new SecureRandom().nextBytes(randomBytes);
        String apiKey = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);

        String hashedKey = passwordEncoder.encode(apiKey);

        ApiKeyEntity apiKeyEntity = ApiKeyEntity.builder()
                .keyHash(hashedKey)
                .build();
        apiRepository.save(apiKeyEntity);

        return apiKey;
    }

    public boolean isValid(String apiKey) {
        return apiRepository.findAll()
                .stream()
                .anyMatch(entity -> passwordEncoder.matches(apiKey, entity.getKeyHash()));
    }
}
