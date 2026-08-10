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
        public AuthUserEntity helper;
        public List<ChatMessageEntity> chats;
        public boolean isArchived;
    }

    @Data
    public static class ChatCreateDto {

        public String firstMessage;
    }

    @Data
    public static class ChatMessageCreateDto {

        public String content;
    }
}
