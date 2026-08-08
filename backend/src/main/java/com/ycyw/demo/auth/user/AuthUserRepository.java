package com.ycyw.demo.auth.user;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface AuthUserRepository extends ReactiveCrudRepository<AuthUserEntity, Long> {
    Mono<AuthUserEntity> findByUsername(String username);
    Mono<AuthUserEntity> findByEmail(String email);
    Mono<AuthUserEntity> findFirstByRole(String role);
}
