package com.demo.user.controller;

import com.demo.user.model.ApiResponse;
import com.demo.user.model.UserDto;
import com.demo.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// OWN endpoints of this service (the API contract that other services depend on)
// BREAKING CHANGE (Level 8): URL versioned from /api/v2/users → /api/v3/users
@RestController
@RequestMapping("/api/v3/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<UserDto>> getAll() {
        List<UserDto> users = service.getAll();
        return new ApiResponse<>(users, "success", "Users fetched", System.currentTimeMillis(), users.size());
    }

    @GetMapping("/{id}")
    public ApiResponse<UserDto> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(u -> new ApiResponse<>(u, "success", "User found", System.currentTimeMillis(), 1))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
}
