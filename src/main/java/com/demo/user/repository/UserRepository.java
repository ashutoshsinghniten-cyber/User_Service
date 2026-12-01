package com.demo.user.repository;

import com.demo.user.model.AddressDto;
import com.demo.user.model.PreferencesDto;
import com.demo.user.model.UserDto;
import com.demo.user.model.UserRole;
import com.demo.user.model.UserStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// R of data layer: in-memory data (replace with a real DB later)
@Repository
public class UserRepository {

    private final List<UserDto> data = List.of(
            new UserDto(
                    1L, "Amit", "Kumar", "amit@example.com", "+91-9876543210",
                    new AddressDto("12 MG Road", "Mumbai", "Maharashtra", "400001"),
                    new PreferencesDto("Hindi", "Asia/Kolkata", true),
                    UserStatus.ACTIVE, UserRole.ADMIN,
                    List.of("READ", "WRITE", "DELETE"),
                    1700000000000L, 1700000001000L),
            new UserDto(
                    2L, "Priya", "Sharma", "priya@example.com", "+91-9123456789",
                    new AddressDto("45 Park Street", "Delhi", "Delhi", "110001"),
                    new PreferencesDto("English", "Asia/Kolkata", false),
                    UserStatus.INACTIVE, UserRole.CUSTOMER,
                    List.of("READ"),
                    1700000002000L, 1700000003000L));

    public List<UserDto> findAll() {
        return data;
    }

    public Optional<UserDto> findById(Long id) {
        return data.stream().filter(i -> i.id().equals(id)).findFirst();
    }
}
