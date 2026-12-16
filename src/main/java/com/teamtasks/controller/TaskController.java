package com.teamtasks.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.Status;

import com.teamtasks.dto.CreateTaskRequest;
import com.teamtasks.dto.UpdateTaskRequest;
import com.teamtasks.model.Task;
import com.teamtasks.service.TaskService;

import java.util.List;

@Controller("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Get
    public List<Task> findAll() {
        return service.findAll();
    }

    // TODO: Associer les quatre méthodes suivantes à leurs routes, paramètres et corps HTTP.
    // Penser à HTTP 201 pour POST.
    public Task findById(Long id) {
        // TODO: Déléguer la lecture par id.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task create(CreateTaskRequest request) {
        // TODO: Déléguer la création.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task update(
            Long id,
            UpdateTaskRequest request) {
        // TODO: Déléguer la modification.
        throw new UnsupportedOperationException("À compléter");
    }

    public HttpResponse<?> delete(Long id) {
        // TODO: Répondre 204 si la suppression réussit et 404 sinon.
        throw new UnsupportedOperationException("À compléter");
    }
}