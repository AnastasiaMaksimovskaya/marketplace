package com.marketplace.auth.controller;

import com.marketplace.auth.dto.AuthResponseDto;
import com.marketplace.auth.dto.LoginRequestDto;
import com.marketplace.auth.dto.RefreshTokenDto;
import com.marketplace.auth.dto.TokenPairDto;
import com.marketplace.auth.service.AuthService;
import com.marketplace.auth.service.JwtService;
import com.marketplace.auth.utils.CookieUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login (@RequestBody LoginRequestDto loginRequest) {
        TokenPairDto tokenPair = authService.login(loginRequest.getEmail(), loginRequest.getPassword());
        var refreshCookie = CookieUtil.createRefreshCookie(tokenPair.getRefreshToken());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(new AuthResponseDto(tokenPair.getAccessToken(), tokenPair.getUser()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDto> refresh(@CookieValue(name = "refreshToken") String refreshToken) {
        TokenPairDto tokenPair = authService.refresh(refreshToken);
        var refreshCookie = CookieUtil.createRefreshCookie(tokenPair.getRefreshToken());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(new AuthResponseDto(tokenPair.getAccessToken(), tokenPair.getUser()));
    }
    @PostMapping("/logout")
    public ResponseEntity logout(@RequestBody RefreshTokenDto dto) {
        authService.logout(dto.getRefreshToken());
        return ResponseEntity.ok().build();
    }
}
