package com.ansycloud.all.service;

import com.ansycloud.all.dto.conversations.get.ConversationSummary;
import com.ansycloud.all.dto.conversations.get.GetConversationsResponse;
import com.ansycloud.all.dto.conversations.post.ConversationsResponse;
import com.ansycloud.all.model.Conversation;
import com.ansycloud.all.model.Message;
import com.ansycloud.all.model.User;
import com.ansycloud.all.repository.ConversationRepository;
import com.ansycloud.all.repository.MessageRepository;
import com.ansycloud.all.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConversationsService {

    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public ConversationsService(ConversationRepository conversationRepository,
                                MessageRepository messageRepository,
                                UserRepository userRepository) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ConversationsResponse createConversation(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseGet(() -> userRepository.save(new User(userEmail, null, "user")));

        String title = "새 채팅";

        // conversation 한번만 저장
        Conversation conversation = new Conversation(user, title);
        Conversation savedConv = conversationRepository.save(conversation);

        return new ConversationsResponse(
                savedConv.getTitle(),
                savedConv.getId().toString()
        );
    }

    @Transactional
    public List<ConversationSummary> getConversations(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return conversationRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(c -> new ConversationSummary(c.getId().toString(), c.getTitle()))
                .toList();
    }
}