package com.ycyw.demo.auth.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("AUTH_USERS")
public record AuthUserEntity(
    @Id @Column("ID") Long id,
    @Column("USERNAME") String username,
    @Column("EMAIL") String email,
    @Column("ROLE") String role
) {}
