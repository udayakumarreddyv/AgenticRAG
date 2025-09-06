package com.agenticrag.dto;

import com.agenticrag.entity.AgentAction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Chat response DTO containing AI assistant's response.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse {
    
    private UUID messageId;
    private String content;
    private List<CitationDto> citations;
    private List<AgentActionDto> actions;
    private Integer tokenCount;
    private Long processingTimeMs;
    private LocalDateTime createdAt;
    private Boolean isStreaming;
}

/**
 * Citation DTO for document references.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class CitationDto {
    private UUID documentId;
    private String documentName;
    private String chunkContent;
    private Double relevanceScore;
    private Integer pageNumber;
}

/**
 * Agent action DTO for AI actions.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class AgentActionDto {
    private UUID actionId;
    private AgentAction.ActionType actionType;
    private String description;
    private Object result;
    private AgentAction.ActionStatus status;
    private LocalDateTime createdAt;
}
