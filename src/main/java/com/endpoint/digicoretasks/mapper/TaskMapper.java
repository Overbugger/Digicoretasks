package com.endpoint.digicoretasks.mapper;

import com.endpoint.digicoretasks.dto.TaskCreateRequest;
import com.endpoint.digicoretasks.dto.TaskResponse;
import com.endpoint.digicoretasks.entity.Task;
import com.endpoint.digicoretasks.entity.User;
import com.endpoint.digicoretasks.enums.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskResponse toTaskResponse(Task task) {
        if (task == null) {
            return null;
        }
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .userId(task.getUser().getId())
                .build();
    }

    public Task toTask(TaskCreateRequest request, User user) {
        if (request == null) {
            return null;
        }
        return Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(TaskStatus.PENDING)
                .user(user)
                .build();
    }
}
