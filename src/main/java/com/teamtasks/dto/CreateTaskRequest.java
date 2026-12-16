package com.teamtasks.dto;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record CreateTaskRequest(
    String title,
    String description
) {}