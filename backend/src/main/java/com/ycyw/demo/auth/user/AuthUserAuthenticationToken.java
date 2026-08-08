package com.ycyw.demo.auth.user;

import java.util.Collection;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

public class AuthUserAuthenticationToken extends AbstractAuthenticationToken {

    private final AuthUserEntity principal;
    private final Jwt jwt;

    public AuthUserAuthenticationToken(
        AuthUserEntity principal,
        Jwt jwt,
        Collection<? extends GrantedAuthority> authorities
    ) {
        super(authorities);
        this.principal = principal;
        this.jwt = jwt;
        setAuthenticated(true);
    }

    @Override
    public Object getPrincipal() {
        return principal;
    }

    @Override
    public Object getCredentials() {
        return jwt;
    }
}
