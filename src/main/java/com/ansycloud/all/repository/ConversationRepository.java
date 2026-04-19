package com.ansycloud.all.repository;

import com.ansycloud.all.model.Conversation;
import com.ansycloud.all.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, UUID> {
    List<Conversation> findByUserOrderByCreatedAtDesc(User user);
}
