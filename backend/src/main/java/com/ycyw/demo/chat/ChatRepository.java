package com.ycyw.demo.chat;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ChatRepository extends ReactiveCrudRepository<ChatEntity, Long> {
    Flux<ChatEntity> findByClientId(long clientId);
    Flux<ChatEntity> findByHelperId(long helperId);
}
