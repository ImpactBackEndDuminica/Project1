package com.impact.lessons.services;

import com.impact.lessons.Entity.UserEntity;
import com.impact.lessons.Enums.Role;
import com.impact.lessons.Repository.UserRepository;
import com.impact.lessons.dto.UserRequestDTO;
import com.impact.lessons.dto.UserResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponseDTO createUser(UserRequestDTO request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }

        UserEntity user = new UserEntity();
        user.setFullName(request.firstName() + " " + request.lastName());
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setRole(Role.USER);

        return toResponse(userRepository.save(user));
    }

    private UserResponseDTO toResponse(UserEntity user) {
        String[] name = user.getFullName().split(" ", 2);
        String firstName = name[0];
        String lastName = name.length > 1 ? name[1] : "";
        return new UserResponseDTO(user.getId(), firstName, lastName, user.getEmail(), user.getRole());
    }
}
