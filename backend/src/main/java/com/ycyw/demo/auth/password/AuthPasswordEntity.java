package com.ycyw.demo.auth.password;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("AUTH_PASSWORDS")
public record AuthPasswordEntity(
    @Id @Column("ID") Long id,
    @Column("AUTH_USER_ID") Long authUserId,
    @Column("PASSWORD") String password
) {}
