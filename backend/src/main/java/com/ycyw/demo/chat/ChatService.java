package com.ycyw.demo.chat;

import com.ycyw.demo.auth.user.AuthUserEntity;
import com.ycyw.demo.auth.user.AuthUserService;
import com.ycyw.demo.chat.ChatDtos.ChatWithMessagesAndUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final AuthUserService userService;

    public Flux<ChatEntity> findAllChatsByClientId(long clientId) {
        return chatRepository.findAllByClientId(clientId);
    }

    public Flux<ChatEntity> findAllChatsBySellerId(long sellerId) {
        return chatRepository.findAllBySellerId(sellerId);
    }

    public Flux<ChatMessageEntity> findAllMessageByChatId(long chatId) {
        return chatMessageRepository.findAllByChatId(chatId);
    }

    public Mono<ChatEntity> insertChat(long userIdClient, long userIdSeller) {
        return chatRepository.insert(userIdClient, userIdSeller);
    }

    public Mono<ChatMessageEntity> insertMessage(long chatId, long userId, String content) {
        return chatMessageRepository.insert(chatId, userId, content);
    }

    public Mono<ChatWithMessagesAndUser> getFullChatById(long chatId) {
        return ReactiveSecurityContextHolder.getContext()
            .map(SecurityContext::getAuthentication)
            .filter(Authentication::isAuthenticated)
            .map(Authentication::getPrincipal)
            .cast(AuthUserEntity.class)
            .switchIfEmpty(Mono.error(new AccessDeniedException("User not authenticated")))
            .flatMap(user ->
                chatRepository
                    .findById(chatId)
                    .filter(chat -> chat.clientId() == 1 || chat.helperId() == 1)
                    .switchIfEmpty(Mono.error(new AccessDeniedException("Unauthorized")))
                    .flatMap(chat ->
                        Mono.zip(
                            userService.findById(chat.clientId()),
                            userService.findById(chat.helperId()),
                            chatMessageRepository.findAllByChatId(chatId).collectList()
                        ).map(tuple ->
                            ChatWithMessagesAndUser.builder()
                                .id(chatId)
                                .client(tuple.getT1())
                                .seller(tuple.getT2())
                                .chats(tuple.getT3())
                                .build()
                        )
                    )
            );
    }
}
