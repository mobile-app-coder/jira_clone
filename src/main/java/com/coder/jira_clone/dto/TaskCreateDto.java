package com.coder.jira_clone.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class TaskCreateDto {
    private String title;
    private String description;
    private String status;
    private String priority;
    private Long assigneeId;
    private Long reporterId;

    private List<MultipartFile> files;
}
