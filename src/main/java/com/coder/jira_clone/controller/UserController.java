package com.coder.jira_clone.controller;

import com.coder.jira_clone.dto.SaveUserDto;
import com.coder.jira_clone.dto.UserDto;
import com.coder.jira_clone.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/cerate")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody SaveUserDto dto) {
        return ResponseEntity.ok(userService.create(dto));
    }


    @GetMapping("/profile/{id}")
    public ResponseEntity<UserDto> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getProfile(id));
    }

    @GetMapping("/users")
    public ResponseEntity<Page<UserDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir) {
        return ResponseEntity.ok(userService.getAll(page, size, sortBy, sortDir));
    }


}
