package com.ansycloud.all.dto.user;

public record CreateUserRequest(
        String email,
        String password
) {}
