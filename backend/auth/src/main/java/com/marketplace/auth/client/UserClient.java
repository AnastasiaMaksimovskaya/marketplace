package com.marketplace.auth.client;

import com.marketplace.auth.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserClient {
    private final RestTemplate restTemplate;

    public UserDto getUserByEmail (String email) {
        return restTemplate.getForObject(
                "http://user-service:8082/users/email?email=" + email,
                UserDto.class
        );
    }
}
