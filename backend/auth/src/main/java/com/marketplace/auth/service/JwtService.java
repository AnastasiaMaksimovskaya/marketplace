package com.marketplace.auth.service;

import com.marketplace.auth.dto.UserDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.security.*;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class JwtService {
    @Value("${jwt.secret}")
    private String secret;

    private final ObjectMapper objectMapper;


    private static PrivateKey privateKey;
    @Getter
    private static PublicKey publicKey;

    private static final long JWT_ACCESS_EXPIRATION = 1000 * 60 * 60 * 24;
    private static final long JWT_REFRESH_EXPIRATION = 7 * 24 * 60 * 60 * 1000;

    @PostConstruct
    public void init() {
        KeyPairGenerator kpg = null;
        try {
            kpg = KeyPairGenerator.getInstance("RSA");
            kpg.initialize(2048);
            KeyPair keyPair = kpg.generateKeyPair();
            privateKey = keyPair.getPrivate();
            publicKey = keyPair.getPublic();
        } catch (NoSuchAlgorithmException e) {
            log.error(e.getMessage());
        }
    }

    public String generateAccessToken(UserDto userDto) {
        HashMap<String, Object> claims = new HashMap<>();
        claims.put("roles", userDto.getRole());
        return generateToken(claims, userDto, JWT_ACCESS_EXPIRATION);
    }

    public String generateRefreshToken(UserDto userDto) {
        return generateToken(new HashMap<>(), userDto, JWT_REFRESH_EXPIRATION);
    }

    public boolean isValidToken(String token, UserDetails userDetails) {
        String userNameFromToken = extractUsername(token);
        return (userNameFromToken.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private String generateToken(Map<String, Object> extraClaims, UserDto userDto, long duration) {
        return Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(userDto.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + duration))
                .signWith(privateKey, SignatureAlgorithm.RS256)
                .compact();
    }

    public String getJwks() {

        java.security.interfaces.RSAPublicKey rsaPublicKey = (java.security.interfaces.RSAPublicKey) publicKey;
        String n = Base64.getUrlEncoder().withoutPadding().encodeToString(rsaPublicKey.getModulus().toByteArray());
        String e = Base64.getUrlEncoder().withoutPadding().encodeToString(rsaPublicKey.getPublicExponent().toByteArray());

        Map<String, Object> jwk = new HashMap<>();
        jwk.put("kty", "RSA");
        jwk.put("kid", "key1");
        jwk.put("use", "sig");
        jwk.put("alg", "RS256");
        jwk.put("n", n);
        jwk.put("e", e);

        Map<String, Object> jwks = new HashMap<>();
        jwks.put("keys", new Map[]{jwk});

        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jwks);
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    private Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(publicKey).build().parseClaimsJws(token).getBody();
    }

}
