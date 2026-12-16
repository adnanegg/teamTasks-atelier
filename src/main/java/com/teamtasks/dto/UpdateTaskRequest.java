package com.teamtasks.dto;

import com.teamtasks.model.TaskStatus;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record UpdateTaskRequest(
    String title,
    String description,
    TaskStatus status
) {}
