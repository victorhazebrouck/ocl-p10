package com.ycyw.demo.auth.password;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthPasswordService {

    private final PasswordEncoder passwordEncoder;
    private final AuthPasswordRepository authPasswordRepository;

    public Mono<AuthPasswordEntity> linkToAuthUser(long userId, String rawPassword) {
        var encoderPwd = passwordEncoder.encode(rawPassword);
        var authPwd = new AuthPasswordEntity(null, userId, encoderPwd);
        return authPasswordRepository.save(authPwd);
    }

    public Mono<Boolean> isPasswordCorrect(long userId, String rawPassword) {
        return authPasswordRepository
            .findByAuthUserId(userId)
            .map(user -> passwordEncoder.matches(rawPassword, user.password()));
    }
}
