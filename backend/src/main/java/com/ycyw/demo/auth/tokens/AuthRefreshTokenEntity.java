package com.ycyw.demo.auth.tokens;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("AUTH_REFRESH_TOKENS")
public record AuthRefreshTokenEntity(
    @Id @Column("ID") Long id,
    @Column("REFRESH_TOKEN") String refreshToken,
    @Column("AUTH_USER_ID") Long authUserId,
    @Column("EXPIRATION_DATE") Instant expirationDate
) {}
