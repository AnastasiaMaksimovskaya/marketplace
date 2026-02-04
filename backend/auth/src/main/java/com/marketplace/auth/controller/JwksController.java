package com.marketplace.auth.controller;

import com.marketplace.auth.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
public class JwksController {

    private final JwtService jwtService;

    @GetMapping("/.well-known/jwks.json")
    public ResponseEntity<String> getJwks() throws Exception {
        String jwks = jwtService.getJwks();
        return ResponseEntity.ok()
                .header("Content-Type", "application/json")
                .body(jwks);
    }
}
