package com.endpoint.digicoretasks.dto;

import java.util.UUID;

import com.endpoint.digicoretasks.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

    private UUID id;

    private String title;

    private String description;

    private TaskStatus status;

    private UUID userId;
}