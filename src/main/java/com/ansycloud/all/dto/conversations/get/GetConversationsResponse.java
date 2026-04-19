package com.ansycloud.all.dto.conversations.get;

import java.time.LocalDateTime;

public record GetConversationsResponse(
        String id,
        String title,
        LocalDateTime createdAt
) {
}
