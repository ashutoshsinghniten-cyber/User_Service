package com.demo.user.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 8 - Full Overhaul):
//   1. name split into firstName + lastName
//   2. email renamed to emailAddress
//   3. phone added (new required field)
//   4. address added as nested AddressDto
//   5. preferences added as nested PreferencesDto
//   6. role added as UserRole enum
//   7. permissions added as List<String>
//   8. createdAt added as long
//   9. updatedAt added as long
//  10. badges + projects removed (complete restructure)
public record UserDto(
        Long id,
        String firstName,
        String lastName,
        String emailAddress,
        String phone,
        AddressDto address,
        PreferencesDto preferences,
        UserStatus status,
        UserRole role,
        List<String> permissions,
        long createdAt,
        long updatedAt
) {}
