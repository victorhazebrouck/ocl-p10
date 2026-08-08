package com.ycyw.demo.auth.user;

import com.ycyw.demo.auth.tokens.AuthAccessTokenService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthUserJwtAuthenticationConverter
    implements Converter<Jwt, Mono<AbstractAuthenticationToken>>
{

    private final AuthAccessTokenService tokenService;

    @Override
    public Mono<AbstractAuthenticationToken> convert(Jwt jwt) {
        var user = tokenService.decodeJwt(jwt);
        var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + user.role()));
        return Mono.just(new AuthUserAuthenticationToken(user, jwt, authorities));
    }
}
