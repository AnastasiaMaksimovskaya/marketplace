package com.marketplace.auth.service;

import com.marketplace.auth.client.UserClient;
import com.marketplace.auth.dto.AuthResponseDto;
import com.marketplace.auth.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final RedisTemplate<String, String> redisTemplate;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserClient userClient;


    public AuthResponseDto login(String email, String password) {
        UserDto user = userClient.getUserByEmail(email);
        if (user == null) {
            throw new RuntimeException("Invalid email");
        } else if (!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        redisTemplate.opsForValue().set("refresh:" + refreshToken, user.getEmail(), Duration.ofDays(7));
        return new AuthResponseDto(accessToken, refreshToken);
    }

    public AuthResponseDto refresh(String refreshToken) {
        String email = redisTemplate.opsForValue().get("refresh:" + refreshToken);
        if (email == null) {
            throw new RuntimeException("Invalid refresh token");
        }
        UserDto user = userClient.getUserByEmail(email);

        String newAccessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);

        redisTemplate.opsForValue().set("refresh:" + email, newRefreshToken, Duration.ofDays(7));

        return new AuthResponseDto(newAccessToken, newRefreshToken);
    }

    public void logout(String refreshToken) {
        redisTemplate.delete("refresh:" + refreshToken);
    }
}
