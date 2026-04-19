package com.ansycloud.all.dto.messages;

import java.time.LocalDateTime;

public record MessagesResponse(
        String role,
        String content,
        LocalDateTime createdAt
) {
}
