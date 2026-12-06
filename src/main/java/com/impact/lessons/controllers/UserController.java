package com.impact.lessons.controllers;

import com.impact.lessons.dto.UserRequestDTO;
import com.impact.lessons.dto.UserResponseDTO;
import com.impact.lessons.services.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    public List<UserResponseDTO> getAll() {
        return userService.getAllUsers();
    }

    @PutMapping("/create_user")
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO user) {
        return userService.createUser(user);
    }
}
