package com.ycyw.demo.auth.user;

import com.ycyw.demo.auth.tokens.AuthAccessTokenService;
import com.ycyw.demo.auth.tokens.AuthRefreshTokensService;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@Validated
@RestController
@RequiredArgsConstructor
public class AuthUserController {

    private final AuthUserService authUserService;
    private final AuthAccessTokenService accessTokenService;
    private final AuthRefreshTokensService refreshTokensService;

    @PostMapping("/auth/signup")
    Mono<TokensResponse> signup(@RequestBody SignRequest body) {
        return authUserService
            .signupEmailPassword(body.email(), body.password(), "USER")
            .zipWhen(user -> refreshTokensService.issueNewRefreshToken(user.id()))
            .map(tuple -> {
                var accessToken = accessTokenService.encodeAuthUser(tuple.getT1());
                var refreshToken = tuple.getT2().refreshToken();
                return new TokensResponse(refreshToken, accessToken);
            });
    }

    @PostMapping("/auth/signin")
    @ResponseStatus(HttpStatus.OK)
    Mono<TokensResponse> signin(@RequestBody SignRequest body) {
        return authUserService
            .signInEmailPassword(body.email(), body.password())
            .zipWhen(user -> refreshTokensService.issueNewRefreshToken(user.id()))
            .map(tuple -> {
                var accessToken = accessTokenService.encodeAuthUser(tuple.getT1());
                var refreshToken = tuple.getT2().refreshToken();
                return new TokensResponse(refreshToken, accessToken);
            });
    }

    @PostMapping("/auth/refresh")
    Mono<TokensResponse> refresh(@RequestBody TokensRequest body) {
        return refreshTokensService
            .rotateRefreshToken(body.refreshToken())
            .zipWhen(refreshToken -> authUserService.findById(refreshToken.authUserId()))
            .map(tuple -> {
                var accessToken = accessTokenService.encodeAuthUser(tuple.getT2());
                var refreshToken = tuple.getT1().refreshToken();
                return new TokensResponse(refreshToken, accessToken);
            });
    }

    @GetMapping("/auth/me")
    Mono<AuthUserEntity> me(@AuthenticationPrincipal AuthUserEntity user) {
        return Mono.just(user);
    }
}

record SignRequest(@NotEmpty String email, @NotEmpty String password) {}

record TokensRequest(String refreshToken) {}

record TokensResponse(String refreshToken, String accessToken) {}
