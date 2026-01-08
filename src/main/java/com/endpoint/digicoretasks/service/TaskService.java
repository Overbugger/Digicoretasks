package com.endpoint.digicoretasks.service;

import com.endpoint.digicoretasks.dto.TaskCreateRequest;
import com.endpoint.digicoretasks.dto.TaskResponse;
import com.endpoint.digicoretasks.dto.TaskStatusUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    TaskResponse createTask(TaskCreateRequest request);
    List<TaskResponse> getTasksByUserId(UUID userId, int page, int size);
    TaskResponse updateTaskStatus(UUID taskId, TaskStatusUpdateRequest request);
}
