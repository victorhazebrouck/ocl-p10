package com.ycyw.demo.chat;

import com.ycyw.demo.auth.user.AuthUserEntity;
import com.ycyw.demo.auth.user.AuthUserService;
import com.ycyw.demo.chat.ChatDtos.ChatWithMessagesAndUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final AuthUserService userService;

    public Flux<ChatEntity> findAllChatsByClientId(long clientId) {
        return chatRepository.findByClientId(clientId);
    }

    public Flux<ChatEntity> findAllChatsByHelperId(long helperId) {
        return chatRepository.findByHelperId(helperId);
    }

    public Flux<ChatMessageEntity> findAllMessageByChatId(long chatId) {
        return chatMessageRepository.findByChatId(chatId);
    }

    @Transactional
    public Mono<ChatEntity> createNewChat(long userIdClient, String firstMessage) {
        return userService
            .findAvailableHelper()
            .flatMap(helper ->
                chatRepository.save(new ChatEntity(null, userIdClient, helper.id(), false))
            )
            .delayUntil(chat -> {
                var msg = new ChatMessageEntity(null, chat.id(), userIdClient, firstMessage);
                return chatMessageRepository.save(msg);
            });
    }

    public Mono<ChatMessageEntity> insertMessage(long chatId, long userId, String content) {
        var msg = new ChatMessageEntity(null, chatId, userId, content);
        return chatMessageRepository.save(msg);
    }

    public Mono<ChatEntity> archiveChatById(long chatId, AuthUserEntity user) {
        return chatRepository
            .findById(chatId)
            .map(chat -> new ChatEntity(chat.id(), chat.clientId(), chat.helperId(), true))
            .flatMap(chat -> chatRepository.save(chat));
    }

    public Mono<ChatWithMessagesAndUser> getFullChatById(long userId, long chatId) {
        return chatRepository
            .findById(chatId)
            .filter(chat -> chat.clientId() == userId || chat.helperId() == userId)
            .switchIfEmpty(Mono.error(new AccessDeniedException("Unauthorized")))
            .flatMap(chat ->
                Mono.zip(
                    userService.findById(chat.clientId()),
                    userService.findById(chat.helperId()),
                    chatMessageRepository.findByChatId(chatId).collectList()
                ).map(tuple ->
                    ChatWithMessagesAndUser.builder()
                        .id(chatId)
                        .client(tuple.getT1())
                        .helper(tuple.getT2())
                        .chats(tuple.getT3())
                        .isArchived(chat.isArchived())
                        .build()
                )
            );
    }
}
