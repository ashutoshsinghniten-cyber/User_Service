package com.demo.user.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 4 - v3):
//   1. badges added as List<String>
//   2. projects added as List<ProjectDto> (list of nested objects)
public record UserDto(Long id, String name, String email, List<String> badges, List<ProjectDto> projects) {}
