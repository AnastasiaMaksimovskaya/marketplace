package com.marketplace.auth.utils;

import org.springframework.http.ResponseCookie;

import java.time.Duration;

public class CookieUtil {

    private CookieUtil() {
    }

    /**
     * Создаёт HttpOnly refreshToken cookie с безопасными настройками.
     *
     * @param refreshToken сам refreshToken
     * @return ResponseCookie, готовый к установке в header
     */
    public static ResponseCookie createRefreshCookie(String refreshToken) {
        return ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(true)
                .path("/auth/refresh")
                .maxAge(Duration.ofDays(7))
                .sameSite("Strict")
                .build();
    }
}
