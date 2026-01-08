package com.endpoint.digicoretasks.controller;

import java.util.UUID;

import com.endpoint.digicoretasks.dto.TaskResponse;
import com.endpoint.digicoretasks.dto.UserCreateRequest;
import com.endpoint.digicoretasks.dto.UserResponse;
import com.endpoint.digicoretasks.service.TaskService;
import com.endpoint.digicoretasks.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final TaskService taskService;

    public UserController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
        UserResponse response = userService.createUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        UserResponse response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<TaskResponse>> getUserTasks(
            @PathVariable UUID id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<TaskResponse> responses = taskService.getTasksByUserId(id, page, size);
        return ResponseEntity.ok(responses);
    }
}
