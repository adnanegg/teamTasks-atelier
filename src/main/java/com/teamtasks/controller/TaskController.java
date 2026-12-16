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
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.http.annotation.Status;

import com.teamtasks.dto.CreateTaskRequest;
import com.teamtasks.dto.UpdateTaskRequest;
import com.teamtasks.model.Task;
import com.teamtasks.model.TaskStatus;
import com.teamtasks.service.TaskService;

import java.util.List;
import java.util.Optional;

@Controller("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Get
    public List<Task> findAll(@QueryValue Optional<TaskStatus> status) {
        return status.map(service::findByStatus).orElseGet(service::findAll);
    }

    @Get("/{id}")
    public Task findById(Long id) {
        return service.findById(id);
    }

    @Post
    @Status(HttpStatus.CREATED)
    public Task create(@Body CreateTaskRequest request) {
        return service.create(request);
    }

    @Put("/{id}")
    public Task update(
            @PathVariable Long id,
            @Body UpdateTaskRequest request) {
        return service.update(id, request);
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return HttpResponse.noContent();
        }

        return HttpResponse.notFound();
    }
}