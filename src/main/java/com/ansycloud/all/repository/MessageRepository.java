package com.ansycloud.all.repository;

import com.ansycloud.all.model.Conversation;
import com.ansycloud.all.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    List<Message> findByConversationIdOrderByCreatedAtAsc(UUID conversationId);

    List<Message> findTop10ByConversationOrderByCreatedAtAsc(Conversation conv);
}
