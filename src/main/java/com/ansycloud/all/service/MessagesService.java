package com.ansycloud.all.service;

import com.ansycloud.all.dto.messages.MessagesResponse;
import com.ansycloud.all.model.Conversation;
import com.ansycloud.all.model.Message;
import com.ansycloud.all.repository.ConversationRepository;
import com.ansycloud.all.repository.MessageRepository;
import com.ansycloud.all.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MessagesService {

    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessagesService(ConversationRepository conversationRepository,
                                MessageRepository messageRepository,
                                UserRepository userRepository) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public List<MessagesResponse> getMessages(String userEmail, String conversationId) {
        UUID uuid = UUID.fromString(conversationId);

        // conversations 테이블에서 조회
        Conversation conversation = conversationRepository.findById(uuid)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        //요청자의 email이 맞는지 확인
        if (!conversation.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("해당 대화에 대한 접근 권한이 없습니다.");
        }

        // messages 조회 후 반환
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(uuid)
                .stream()
                .map(message -> new MessagesResponse(
                        message.getRole(),
                        message.getContent(),
                        message.getCreatedAt()
                ))
                .toList();
    }
}
