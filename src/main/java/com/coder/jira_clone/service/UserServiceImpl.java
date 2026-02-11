package com.coder.jira_clone.service;

import com.coder.jira_clone.dto.SaveUserDto;
import com.coder.jira_clone.dto.UserDto;
import com.coder.jira_clone.entity.User;
import com.coder.jira_clone.mapper.UserMapper;
import com.coder.jira_clone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public UserDto create(SaveUserDto dto) {
        final User user = userRepository.save(
                userMapper.toEntity(dto));
        return userMapper.toDto(user);

    }

    @Override
    public UserDto getProfile(Long id) {
        final User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toDto(user);
    }

    @Override
    public Page<UserDto> getAll(int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.valueOf(sortDir), sortBy);
        return userRepository.findAll(pageable)
                .map(userMapper::toDto);
    }


}
