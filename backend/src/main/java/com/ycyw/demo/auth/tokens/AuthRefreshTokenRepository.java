package com.ycyw.demo.auth.tokens;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface AuthRefreshTokenRepository
    extends ReactiveCrudRepository<AuthRefreshTokenEntity, Long>
{
    Mono<AuthRefreshTokenEntity> findByRefreshToken(String refreshToken);
}
