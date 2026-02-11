package com.coder.jira_clone.mapper;

import com.coder.jira_clone.dto.TaskCreateDto;
import com.coder.jira_clone.dto.TaskDto;
import com.coder.jira_clone.dto.TaskFileDto;
import com.coder.jira_clone.entity.Task;
import com.coder.jira_clone.entity.TaskFile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface TaskMapper {

    @Mapping(target = "url", expression = "java(\"/api/files/\" + file.getUuid())")
    TaskFileDto toFileDto(TaskFile file);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "assigneeId", ignore = true)
    @Mapping(target = "reporterId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Task toEntity(TaskCreateDto dto);

    @Mapping(target = "assigneeId", ignore = true)
    @Mapping(target = "reporterId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateEntity(TaskCreateDto dto, @MappingTarget Task task);

    @Mapping(target = "assignee", source = "assigneeId")
    @Mapping(target = "reporter", source = "reporterId")
    TaskDto toDto(Task task);
}
