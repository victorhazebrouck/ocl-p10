package com.ycyw.demo.chat;

import lombok.RequiredArgsConstructor;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
// import org.springframework.data.repository.reactive.ReactiveCrudRepository;

@Repository
@RequiredArgsConstructor
public class ChatRepository {

    private final R2dbcEntityTemplate template;

    public Flux<ChatEntity> findAllBySellerId(long userId) {
        return template.select(
            Query.query(Criteria.where("seller_id").is(userId)),
            ChatEntity.class
        );
    }

    public Flux<ChatEntity> findAllByClientId(long userId) {
        return template.select(
            Query.query(Criteria.where("client_id").is(userId)),
            ChatEntity.class
        );
    }

    public Mono<ChatEntity> insert(long userIdClient, long userIdSeller) {
        return template.insert(new ChatEntity(null, userIdClient, userIdSeller));
    }

    public Mono<ChatEntity> findById(long chatId) {
        return template.selectOne(Query.query(Criteria.where("id").is(chatId)), ChatEntity.class);
    }

    // status de conversation, agent, pris en charge, status evolue, etc...
}
