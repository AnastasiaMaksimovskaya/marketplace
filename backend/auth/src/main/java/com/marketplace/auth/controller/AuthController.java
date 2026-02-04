package com.marketplace.auth.controller;

import com.marketplace.auth.dto.AuthResponseDto;
import com.marketplace.auth.dto.LoginRequestDto;
import com.marketplace.auth.dto.RefreshTokenDto;
import com.marketplace.auth.service.AuthService;
import com.marketplace.auth.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login (@RequestBody LoginRequestDto loginRequest) {
        AuthResponseDto authResponse = authService.login(loginRequest.getEmail(), loginRequest.getPassword());
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDto> refresh(@RequestBody RefreshTokenDto dto) {
        AuthResponseDto authResponse = authService.refresh(dto.getRefreshToken());
        return ResponseEntity.ok(authResponse);
    }
    @PostMapping("/logout")
    public ResponseEntity logout(@RequestBody RefreshTokenDto dto) {
        authService.logout(dto.getRefreshToken());
        return ResponseEntity.ok().build();
    }
}
