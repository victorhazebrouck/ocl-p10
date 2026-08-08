package com.ycyw.demo.chat;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("CHAT_MESSAGES")
public record ChatMessageEntity(
    @Id @Column("ID") Long id,
    @Column("CHAT_ID") Long chatId,
    @Column("OWNER_ID") Long ownerId,
    @Column("CONTENTS") String contents
) {}
