package com.ycyw.demo.auth.user;

import com.ycyw.demo.auth.password.AuthPasswordService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthUserService {

    private final AuthPasswordService authPasswordService;
    private final AuthUserRepository authUserRepository;

    @Transactional
    public Mono<AuthUserEntity> signupEmailPassword(String email, String rawPassword, String role) {
        return authUserRepository
            .save(new AuthUserEntity(null, "", email, role))
            .flatMap(u -> authPasswordService.linkToAuthUser(u.id(), rawPassword).thenReturn(u));
    }

    public Mono<AuthUserEntity> signInEmailPassword(String email, String rawPassword) {
        return authUserRepository
            .findByEmail(email)
            .flatMap(u -> authPasswordService.isPasswordCorrect(u.id(), rawPassword).thenReturn(u))
            .switchIfEmpty(Mono.error(new BadCredentialsException("Invalid email or password")));
    }

    public Mono<AuthUserEntity> findById(long userId) {
        return authUserRepository.findById(userId);
    }

    public Mono<AuthUserEntity> editUser(AuthUserEntity user) {
        return authUserRepository.save(user);
    }

    public Mono<AuthUserEntity> findAvailableHelper() {
        return authUserRepository.findFirstByRole("HELPER");
    }
}
