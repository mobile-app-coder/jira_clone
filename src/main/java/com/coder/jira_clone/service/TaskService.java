package com.coder.jira_clone.service;

import com.coder.jira_clone.dto.TaskCreateDto;
import com.coder.jira_clone.dto.TaskDto;
import com.coder.jira_clone.entity.Task;
import com.coder.jira_clone.entity.TaskFile;
import com.coder.jira_clone.mapper.TaskMapper;
import com.coder.jira_clone.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {
    private final TaskRepository repository;
    private final FileService fileService;
    private final TaskMapper taskMapper;


    @Transactional
    public String createTask(

            TaskCreateDto taskDto
    ) {
        Task task = repository.save(taskMapper.toEntity(taskDto));

        if (taskDto.getFiles() != null) {
            taskDto.getFiles().forEach(file -> {
                TaskFile taskFile = fileService.upload(file);
                taskFile.setTaskId(task);
                fileService.save(taskFile);
            });
        }
        return "Task created successfully";
    }

    @Transactional(readOnly = true)
    public Page<TaskDto> getAll(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        return repository.findAll(PageRequest.of(page, size, sort))
                .map(taskMapper::toDto);
    }
}
