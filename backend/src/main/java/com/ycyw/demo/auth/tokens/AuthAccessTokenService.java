package com.ycyw.demo.auth.tokens;

import com.ycyw.demo.auth.user.AuthUserEntity;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthAccessTokenService {

    private final JwtEncoder encoder;

    public String encodeAuthUser(AuthUserEntity user) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer("demo")
            .subject(user.id().toString())
            .issuedAt(now)
            .expiresAt(now.plusSeconds(3600))
            .claim("username", user.username())
            .claim("email", user.email())
            .claim("role", user.role())
            .build();

        return encoder
            .encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims))
            .getTokenValue();
    }

    public AuthUserEntity decodeJwt(Jwt jwt) {
        return new AuthUserEntity(
            Long.valueOf(jwt.getSubject()),
            jwt.getClaimAsString("username"),
            jwt.getClaimAsString("email"),
            jwt.getClaimAsString("role")
        );
    }
}
