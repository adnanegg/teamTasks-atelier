package com.teamtasks.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record Task(
    Long id,
    String title,
    String description,
    TaskStatus status
) {}

