package com.my.fileservice.service;

import com.my.fileservice.config.JwtService;
import com.my.fileservice.dao.entity.AuthEntity;
import com.my.fileservice.dao.repository.AuthRepository;
import com.my.fileservice.dto.AuthRequestDto;
import com.my.fileservice.dto.AuthResponseDto;
import com.my.fileservice.dto.LoginRequest;
import com.my.fileservice.exception.InvalidCredentialsException;
import com.my.fileservice.mapper.AuthMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;
    private final AuthMapper authMapper;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponseDto register(AuthRequestDto authRequestDto) {
        AuthEntity authEntity = authMapper.toAuthEntity(authRequestDto);
        authEntity.setPassword(passwordEncoder.encode(authRequestDto.getPassword()));
        authRepository.save(authEntity);

        String token = jwtService.generateToken(authRequestDto.getUsername());

        return AuthResponseDto.builder()
                .token(token)
                .build();
    }

    public AuthResponseDto authenticate(LoginRequest loginRequest) {
        AuthEntity authEntity = authRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException(loginRequest.getUsername()));

        if (!passwordEncoder.matches(loginRequest.getPassword(), authEntity.getPassword())) {
            throw new InvalidCredentialsException(loginRequest.getUsername());
        }

        String token = jwtService.generateToken(loginRequest.getUsername());

        return AuthResponseDto.builder()
                .token(token)
                .build();

    }
}
