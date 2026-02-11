package com.coder.jira_clone.controller;

import com.coder.jira_clone.dto.TaskCreateDto;
import com.coder.jira_clone.dto.TaskDto;
import com.coder.jira_clone.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tasks")
public class TaskController {
    final TaskService taskService;

    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> createTask(
            @ModelAttribute("task") TaskCreateDto taskDto
    ) {
        return ResponseEntity.ok(taskService.createTask(taskDto));
    }

    @GetMapping
    public ResponseEntity<Page<TaskDto>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir
    ) {
        return ResponseEntity.ok(taskService.getAll(page, size, sortBy, sortDir));
    }
}
