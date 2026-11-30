package com.demo.user.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 4 - v2):
//   1. languages added as List<String>
//   2. skills added as List<SkillDto> (list of nested objects)
public record UserDto(Long id, String name, String email, List<String> languages, List<SkillDto> skills) {}
