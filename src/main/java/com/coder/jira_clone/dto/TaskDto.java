package com.coder.jira_clone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private UserDto assignee;
    private UserDto reporter;
    private List<TaskFileDto> files;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
