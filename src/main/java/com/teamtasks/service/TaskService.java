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

    public Task findById(Long id) {
        // TODO: Déléguer la recherche au repository.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task create(CreateTaskRequest request) {
        // TODO: Créer la tâche avec le statut initial TODO.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task update(Long id, UpdateTaskRequest request) {
        // TODO: Transmettre les champs modifiés au repository.
        throw new UnsupportedOperationException("À compléter");
    }

    public boolean delete(Long id) {
        // TODO: Déléguer la suppression et récupérer son résultat.
        throw new UnsupportedOperationException("À compléter");
    }
}
