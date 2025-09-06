package com.agenticrag.dto;

import com.agenticrag.entity.Document;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Data Transfer Object for Document entity.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentDto {
    
    private UUID id;
    private String filename;
    private String originalFilename;
    private String contentType;
    private Long fileSize;
    private Document.DocumentStatus status;
    private String processingError;
    private LocalDateTime uploadedAt;
    private Integer chunkCount;
}
