package com.coder.jira_clone.service;


import com.coder.jira_clone.dto.SaveUserDto;
import com.coder.jira_clone.dto.UserDto;
import org.springframework.data.domain.Page;

public interface UserService {

    UserDto create(SaveUserDto dto);

    UserDto getProfile(Long id);

    Page<UserDto> getAll(int page, int size, String sortBy, String sortDir);
}
