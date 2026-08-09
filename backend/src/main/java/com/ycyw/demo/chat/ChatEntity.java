package com.ycyw.demo.chat;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("CHATS")
public record ChatEntity(
    @Id @Column("ID") Long id,
    @Column("CLIENT_ID") Long clientId,
    @Column("HELPER_ID") Long helperId,
    @Column("IS_ARCHIVED") Boolean isArchived
) {}
