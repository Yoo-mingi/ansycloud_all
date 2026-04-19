package com.ansycloud.all.controller;

import com.ansycloud.all.dto.messages.MessagesResponse;
import com.ansycloud.all.service.MessagesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MessagesController {

    private final MessagesService messagesService;

    public MessagesController(MessagesService messagesService) {
        this.messagesService = messagesService;
    }

    @GetMapping("/messages/{conversationId}")
    public ResponseEntity<List<MessagesResponse>> getMessages(
            @RequestHeader("X-User-Email") String userEmail,
            @PathVariable String conversationId) {
        List<MessagesResponse> response = messagesService.getMessages(userEmail, conversationId);
        return ResponseEntity.ok(response);
    }

}
