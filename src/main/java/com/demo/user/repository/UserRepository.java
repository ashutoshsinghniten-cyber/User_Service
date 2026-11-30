package com.demo.user.repository;

import com.demo.user.model.AddressDto;
import com.demo.user.model.DeviceDto;
import com.demo.user.model.UserDto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// R of data layer: in-memory data (replace with a real DB later)
@Repository
public class UserRepository {

    private final List<UserDto> data = List.of(
            new UserDto(1L, "Amit",  "amit@example.com",
                    new AddressDto("12 MG Road", "Mumbai", "Maharashtra", "400001"),
                    List.of("ADMIN", "USER"),
                    List.of(new DeviceDto("d-001", "Mobile", "2026-11-27"),
                            new DeviceDto("d-002", "Laptop", "2026-11-26"))),
            new UserDto(2L, "Priya", "priya@example.com",
                    new AddressDto("45 Park Street", "Delhi", "Delhi", "110001"),
                    List.of("USER"),
                    List.of(new DeviceDto("d-003", "Tablet", "2026-11-25"))));

    public List<UserDto> findAll() {
        return data;
    }

    public Optional<UserDto> findById(Long id) {
        return data.stream().filter(i -> i.id().equals(id)).findFirst();
    }
}
