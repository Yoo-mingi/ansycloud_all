package com.ansycloud.all.dto.user;

public record LoginRequest(
        String email,
        String password
) {}
