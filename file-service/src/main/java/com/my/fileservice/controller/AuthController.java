package com.my.fileservice.controller;

import com.my.fileservice.dto.AuthRequestDto;
import com.my.fileservice.dto.AuthResponseDto;
import com.my.fileservice.dto.LoginRequest;
import com.my.fileservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping
    public ResponseEntity<AuthResponseDto> register(@RequestBody AuthRequestDto authRequestDto) {
        return ResponseEntity.ok(authService.register(authRequestDto));
    }

    @PutMapping
    public ResponseEntity<AuthResponseDto> authenticate(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.authenticate(loginRequest));
    }


}
