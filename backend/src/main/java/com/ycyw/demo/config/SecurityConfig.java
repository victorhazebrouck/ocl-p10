package com.ycyw.demo.config;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import com.ycyw.demo.auth.user.AuthUserJwtAuthenticationConverter;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    SecurityWebFilterChain securityFilterChain(
        ServerHttpSecurity http,
        AuthUserJwtAuthenticationConverter jwtAuthConverter
    ) {
        return http
            .cors(ServerHttpSecurity.CorsSpec::disable)
            .csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(exchange -> {
                exchange.pathMatchers("/scalar/**", "/scalar").permitAll();
                exchange.pathMatchers("/auth/signin", "/auth/signup", "/auth/refresh").permitAll();
                // exchange.anyExchange().authenticated();
                exchange.anyExchange().permitAll();
            })
            .oauth2ResourceServer(oauth2 -> {
                oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter));
            })
            .build();
    }

    SecretKey key = new SecretKeySpec("abcdefghijklmnopqrstuvwxyz123456".getBytes(), "HmacSHA256");

    @Bean
    ReactiveJwtDecoder jwtDecoder() {
        return NimbusReactiveJwtDecoder.withSecretKey(this.key).build();
    }

    @Bean
    JwtEncoder jwtEncoder() {
        return new NimbusJwtEncoder(new ImmutableSecret<>(key));
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
