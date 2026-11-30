package com.demo.user.repository;

import com.demo.user.model.ProjectDto;
import com.demo.user.model.UserDto;
import com.demo.user.model.UserStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// R of data layer: in-memory data (replace with a real DB later)
@Repository
public class UserRepository {

    private final List<UserDto> data = List.of(
            new UserDto(1L, "Amit", "amit@example.com",
                    List.of("Gold", "Top Contributor"),
                    List.of(new ProjectDto("E-Commerce App", "Spring Boot", "6 months"),
                            new ProjectDto("Chat App",       "React",       "3 months")),
                    UserStatus.ACTIVE),
            new UserDto(2L, "Priya", "priya@example.com",
                    List.of("Silver"),
                    List.of(new ProjectDto("ML Pipeline", "Python", "4 months")),
                    UserStatus.INACTIVE));

    public List<UserDto> findAll() {
        return data;
    }

    public Optional<UserDto> findById(Long id) {
        return data.stream().filter(i -> i.id().equals(id)).findFirst();
    }
}
