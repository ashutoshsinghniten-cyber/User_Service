package com.demo.user.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 4):
//   1. roles added as List<String>
//   2. devices added as List<DeviceDto> (list of nested objects)
public record UserDto(Long id, String name, String email, AddressDto address, List<String> roles, List<DeviceDto> devices) {}
