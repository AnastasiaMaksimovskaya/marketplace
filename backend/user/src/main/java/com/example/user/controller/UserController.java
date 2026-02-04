package com.example.user.controller;

import com.example.user.dto.UserRequestDto;
import com.example.user.dto.UserResponseDto;
import com.example.user.entity.EntityCredentials;
import com.example.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final AuthService authService;

    @PostMapping("/register")
    public Mono<UserResponseDto> save(@RequestBody UserRequestDto userRequestDto) {
        return authService.saveUser(userRequestDto);
    }
    @GetMapping("/{email}")
    public Mono<EntityCredentials> getByEmail(@PathVariable String email) {
        return authService.findByEmail(email);
    }

}
