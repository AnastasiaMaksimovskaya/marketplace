package com.example.user.controller;

import com.example.user.dto.UserRequestDto;
import com.example.user.dto.UserResponseDto;
import com.example.user.entity.EntityCredentials;
import com.example.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.net.URI;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final AuthService authService;

    @PostMapping("/register")
    public Mono<UserResponseDto> save(@RequestBody UserRequestDto userRequestDto) {
        return authService.saveUser(userRequestDto);
    }

    @GetMapping("/email")
    public Mono<EntityCredentials> getByEmail(@RequestParam String email) {
        return authService.findByEmail(email);
    }

    @GetMapping("/verify")
    public Mono<Void> verifyByToken(@RequestParam String token, ServerHttpResponse response) {
        return authService.verifyByToken(token).then(Mono.defer(() -> {
                    response.setStatusCode(HttpStatus.FOUND);
                    response.getHeaders().setLocation(URI.create("http://localhost:3000/login?verified=true"));
                    return response.setComplete();
                }))
                .onErrorResume(e -> {
                    response.setStatusCode(HttpStatus.FOUND);
                    response.getHeaders().setLocation(URI.create("http://localhost:3000/login?verified=false"));
                    return response.setComplete();
                });
    }
}
