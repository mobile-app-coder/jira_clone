package com.coder.jira_clone.mapper;

import com.coder.jira_clone.dto.SaveUserDto;
import com.coder.jira_clone.dto.UserDto;
import com.coder.jira_clone.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "username", source = "userName")
    UserDto toDto(User user);

    User toEntity(UserDto dto);

    @Mapping(target = "userName", source = "username")
    User toEntity(SaveUserDto dto);

}
