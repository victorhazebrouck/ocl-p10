package com.ycyw.demo.auth.password;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface AuthPasswordRepository extends ReactiveCrudRepository<AuthPasswordEntity, Long> {
    Mono<AuthPasswordEntity> findByAuthUserId(Long id);
}
