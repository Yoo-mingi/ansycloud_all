package com.ansycloud.all.controller;

import com.ansycloud.all.dto.conversations.get.ConversationSummary;
import com.ansycloud.all.dto.conversations.post.ConversationsResponse;
import com.ansycloud.all.service.ConversationsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ConversationsController {

    private final ConversationsService conversationsService;

    public ConversationsController(ConversationsService conversationsService) {
        this.conversationsService = conversationsService;
    }

    @PostMapping("/conversations")
    public ResponseEntity<ConversationsResponse> createConversation(
            @RequestHeader("X-User-Email") String userEmail) {
        ConversationsResponse response = conversationsService.createConversation(userEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/conversations")
    public ResponseEntity<List<ConversationSummary>> getConversations(
            @RequestHeader("X-User-Email") String userEmail) {
        List<ConversationSummary> response = conversationsService.getConversations(userEmail);
        return ResponseEntity.ok(response);
    }
}
