package com.agenticrag.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Agent action entity representing actions performed by the AI agent.
 */
@Entity
@Table(name = "agent_actions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class AgentAction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id", nullable = false)
    private ChatMessage chatMessage;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false)
    private ActionType actionType;
    
    @Column(columnDefinition = "JSONB")
    private String parameters; // JSON parameters for the action
    
    @Column(columnDefinition = "JSONB")
    private String result; // JSON result of the action
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActionStatus status;
    
    @Column(name = "error_message")
    private String errorMessage;
    
    @Column(name = "execution_time_ms")
    private Long executionTimeMs;
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum ActionType {
        DOCUMENT_SEARCH,
        DOCUMENT_SUMMARIZE,
        DATA_EXTRACTION,
        TICKET_GENERATION,
        POLICY_COMPARISON,
        CUSTOM_ACTION
    }
    
    public enum ActionStatus {
        PENDING, RUNNING, COMPLETED, FAILED
    }
}
