package com.ycyw.demo.chat;

import com.ycyw.demo.auth.user.AuthUserEntity;
import java.util.List;
import lombok.Builder;
import lombok.Data;

public class ChatDtos {

    @Data
    @Builder
    public static class ChatWithMessagesAndUser {

        public long id;
        public AuthUserEntity client;
        public AuthUserEntity seller;
        public List<ChatMessageEntity> chats;
    }

    @Data
    public static class ChatCreateDto {

        public long clientId;
        public long sellerId;
    }

    @Data
    public static class ChatMessageCreateDto {

        public String content;
    }
}
