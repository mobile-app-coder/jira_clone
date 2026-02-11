package com.coder.jira_clone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskFileDto {
    private Long id;
    private UUID uuid;
    private String fileName;
    private String fileType;
    private Long size;
    private String url;
    private Instant createdAt;
}
