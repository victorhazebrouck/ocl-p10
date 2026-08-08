package com.ycyw.demo.chat;

import com.ycyw.demo.chat.ChatDtos.ChatCreateDto;
import com.ycyw.demo.chat.ChatDtos.ChatMessageCreateDto;
import com.ycyw.demo.chat.ChatDtos.ChatWithMessagesAndUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Validated
@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping("/chats")
    @ResponseStatus(HttpStatus.OK)
    public Flux<ChatEntity> getAllChats() {
        return chatService.findAllChatsByClientId(1);
    }

    @PostMapping("/chats")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ChatEntity> postChat(@RequestBody ChatCreateDto body) {
        return chatService.insertChat(body.getClientId(), body.getSellerId());
    }

    @GetMapping("/chats/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<ChatWithMessagesAndUser> getFullChat(@PathVariable long id) {
        return chatService.getFullChatById(id);
    }

    @PostMapping("/chats/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ChatWithMessagesAndUser> postChatMessage(
        @PathVariable long id,
        @RequestBody ChatMessageCreateDto chat
    ) {
        return ReactiveSecurityContextHolder.getContext()
            .map(SecurityContext::getAuthentication)
            .filter(Authentication::isAuthenticated)
            .map(Authentication::getName)
            .switchIfEmpty(Mono.error(new AccessDeniedException("User not authenticated")))
            .map(Long::parseLong)
            .flatMap(userId -> chatService.insertMessage(id, userId, chat.getContent()))
            .flatMap(_e -> chatService.getFullChatById(id));
    }
}
