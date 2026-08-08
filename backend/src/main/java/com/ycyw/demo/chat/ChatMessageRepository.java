package com.ycyw.demo.chat;

import lombok.RequiredArgsConstructor;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class ChatMessageRepository {

    private final R2dbcEntityTemplate template;

    public Flux<ChatMessageEntity> findAllByChatId(long chatId) {
        return template.select(
            Query.query(Criteria.where("chat_id").is(chatId)),
            ChatMessageEntity.class
        );
    }

    public Mono<ChatMessageEntity> insert(long chatId, long userId, String content) {
        return template.insert(new ChatMessageEntity(null, chatId, userId, content));
    }
}
