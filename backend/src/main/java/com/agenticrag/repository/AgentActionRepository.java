package com.agenticrag.repository;

import com.agenticrag.entity.AgentAction;
import com.agenticrag.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for AgentAction entity operations.
 */
@Repository
public interface AgentActionRepository extends JpaRepository<AgentAction, UUID> {
    
    /**
     * Find actions by chat message.
     */
    List<AgentAction> findByChatMessageOrderByCreatedAtAsc(ChatMessage chatMessage);
    
    /**
     * Find actions by chat message ID.
     */
    List<AgentAction> findByChatMessageIdOrderByCreatedAtAsc(UUID messageId);
    
    /**
     * Find actions by type.
     */
    List<AgentAction> findByActionType(AgentAction.ActionType actionType);
    
    /**
     * Find actions by status.
     */
    List<AgentAction> findByStatus(AgentAction.ActionStatus status);
    
    /**
     * Find actions by type and status.
     */
    List<AgentAction> findByActionTypeAndStatus(AgentAction.ActionType actionType, 
                                               AgentAction.ActionStatus status);
    
    /**
     * Count actions by chat message.
     */
    long countByChatMessage(ChatMessage chatMessage);
    
    /**
     * Find recent actions by user.
     */
    @Query("SELECT aa FROM AgentAction aa " +
           "JOIN aa.chatMessage cm " +
           "JOIN cm.chatSession cs " +
           "WHERE cs.user.id = :userId " +
           "ORDER BY aa.createdAt DESC")
    List<AgentAction> findRecentActionsByUser(@Param("userId") UUID userId, 
                                             org.springframework.data.domain.Pageable pageable);
}
