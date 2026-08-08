package com.ycyw.demo.auth.tokens;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthRefreshTokensService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final AuthRefreshTokenRepository authRefreshTokenRepository;

    public Mono<AuthRefreshTokenEntity> issueNewRefreshToken(Long userId) {
        return createEntry(userId);
    }

    public Mono<AuthRefreshTokenEntity> rotateRefreshToken(String refreshToken) {
        return authRefreshTokenRepository
            .findByRefreshToken(refreshToken)
            .filter(refreshEntity -> refreshEntity.expirationDate().isAfter(Instant.now()))
            .switchIfEmpty(Mono.error(new AccessDeniedException("Refresh token expired")))
            .flatMap(this::revokeRefreshEntity)
            .flatMap(oldRefreshEntity -> createEntry(oldRefreshEntity.authUserId()));
    }

    private Mono<AuthRefreshTokenEntity> revokeRefreshEntity(AuthRefreshTokenEntity refreshEntity) {
        return authRefreshTokenRepository.delete(refreshEntity).thenReturn(refreshEntity);
    }

    private Mono<AuthRefreshTokenEntity> createEntry(Long userId) {
        var authTk = new AuthRefreshTokenEntity(
            null,
            generateRefreshToken(),
            userId,
            Instant.now().plusSeconds(60 * 60 * 24 * 30)
        );
        return authRefreshTokenRepository.save(authTk);
    }

    private String generateRefreshToken() {
        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
