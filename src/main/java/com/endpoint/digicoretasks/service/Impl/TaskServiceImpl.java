package com.endpoint.digicoretasks.service.Impl;

import java.util.UUID;

import com.endpoint.digicoretasks.dto.TaskCreateRequest;
import com.endpoint.digicoretasks.dto.TaskResponse;
import com.endpoint.digicoretasks.dto.TaskStatusUpdateRequest;
import com.endpoint.digicoretasks.entity.Task;
import com.endpoint.digicoretasks.entity.User;
import com.endpoint.digicoretasks.exception.ResourceNotFoundException;
import com.endpoint.digicoretasks.repository.TaskRepository;
import com.endpoint.digicoretasks.service.TaskService;
import com.endpoint.digicoretasks.service.UserService;
import com.endpoint.digicoretasks.mapper.TaskMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserService userService;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository, UserService userService, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.userService = userService;
        this.taskMapper = taskMapper;
    }

    @Transactional
    public TaskResponse createTask(TaskCreateRequest request) {
        User user = userService.findUserEntityById(request.getUserId());

        Task task = taskMapper.toTask(request, user);

        Task savedTask = taskRepository.save(task);

        return taskMapper.toTaskResponse(savedTask);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByUserId(UUID userId, int page, int size) {

        userService.findUserEntityById(userId);

        Page<Task> tasks = taskRepository.findByUserId(userId, PageRequest.of(page, size));

        return tasks.getContent().stream()
                .map(taskMapper::toTaskResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskResponse updateTaskStatus(UUID taskId, TaskStatusUpdateRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        task.setStatus(request.getStatus());
        Task updatedTask = taskRepository.save(task);

        return taskMapper.toTaskResponse(updatedTask);
    }
}