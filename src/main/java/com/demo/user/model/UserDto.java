package com.demo.user.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 5):
//   1. status added as UserStatus enum (new required field)
public record UserDto(Long id, String name, String email, List<String> badges, List<ProjectDto> projects, UserStatus status) {}
