package com.teamtasks.model;

import io.micronaut.serde.annotation.Serdeable;

// TODO: Activer la sérialisation et typer le statut avec TaskStatus.
public record Task(
     Long id,
     String title,
     String description,
     String status
) {}
