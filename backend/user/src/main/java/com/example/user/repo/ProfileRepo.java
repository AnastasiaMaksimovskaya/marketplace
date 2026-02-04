package com.example.user.repo;

import com.example.user.entity.Profile;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface ProfileRepo extends ReactiveCrudRepository<Profile, String> {
}
