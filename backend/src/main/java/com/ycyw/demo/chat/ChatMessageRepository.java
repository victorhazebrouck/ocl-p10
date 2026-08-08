package com.ycyw.demo.chat;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ChatMessageRepository extends ReactiveCrudRepository<ChatMessageEntity, Long> {
    Flux<ChatMessageEntity> findByChatId(long chatId);
    // Flux<ChatMessageEntity> findByHelperId(long helperId);
}
