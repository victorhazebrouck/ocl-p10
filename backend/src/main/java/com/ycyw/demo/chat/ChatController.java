package com.ycyw.demo.chat;

import com.ycyw.demo.auth.user.AuthUserEntity;
import com.ycyw.demo.chat.ChatDtos.ChatCreateDto;
import com.ycyw.demo.chat.ChatDtos.ChatMessageCreateDto;
import com.ycyw.demo.chat.ChatDtos.ChatWithMessagesAndUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Validated
@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping("/api/chats")
    @ResponseStatus(HttpStatus.OK)
    public Flux<ChatEntity> getAllChats(@AuthenticationPrincipal AuthUserEntity user) {
        return switch (user.role()) {
            case "USER" -> chatService.findAllChatsByClientId(user.id());
            case "HELPER" -> chatService.findAllChatsByHelperId(user.id());
            default -> Flux.error(
                new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid role")
            );
        };
    }

    @PostMapping("/api/chats")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ChatEntity> postChat(
        @RequestBody ChatCreateDto body,
        @AuthenticationPrincipal AuthUserEntity user
    ) {
        return chatService.createNewChat(user.id(), body.getFirstMessage());
    }

    @GetMapping("/api/chats/{id}")
    public Mono<ChatWithMessagesAndUser> getFullChat(
        @PathVariable long id,
        @AuthenticationPrincipal AuthUserEntity user
    ) {
        return chatService.getFullChatById(user.id(), id);
    }

    @PostMapping("/api/chats/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ChatWithMessagesAndUser> postChatMessage(
        @PathVariable long id,
        @RequestBody ChatMessageCreateDto chat,
        @AuthenticationPrincipal AuthUserEntity user
    ) {
        return chatService
            .insertMessage(id, user.id(), chat.getContent())
            .flatMap(_e -> chatService.getFullChatById(user.id(), id));
    }

    @DeleteMapping("/api/chats/{id}")
    public Mono<ChatWithMessagesAndUser> archiveChat(
        @PathVariable long id,
        @AuthenticationPrincipal AuthUserEntity user
    ) {
        return chatService.getFullChatById(user.id(), id);
    }
}
