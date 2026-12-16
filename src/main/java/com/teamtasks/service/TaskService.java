package com.teamtasks.service;

import com.teamtasks.dto.CreateTaskRequest;
import com.teamtasks.dto.UpdateTaskRequest;
import com.teamtasks.model.Task;
import com.teamtasks.model.TaskStatus;
import com.teamtasks.repository.TaskRepository;

import jakarta.inject.Singleton;

import java.util.Comparator;
import java.util.List;

@Singleton
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> findAll() {
        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(Task::id))
                .toList();
    }

    public List<Task> findByStatus(TaskStatus status) {
        return findAll().stream()
                .filter(task -> task.status() == status)
                .toList();
    }

    public Task findById(Long id) {
        return repository.findById(id);
    }

    public Task create(CreateTaskRequest request) {
        return repository.save(
                request.title(),
                request.description(),
                TaskStatus.TODO);
    }

    public Task update(Long id, UpdateTaskRequest request) {
        return repository.update(
                id,
                request.title(),
                request.description(),
                request.status());
    }

    public boolean delete(Long id) {
        return repository.delete(id);
    }
}
