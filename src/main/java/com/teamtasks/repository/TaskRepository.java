package com.teamtasks.repository;

import com.teamtasks.model.Task;
import com.teamtasks.model.TaskStatus;

import io.micronaut.context.annotation.Bean;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Singleton
public class TaskRepository {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(3L);

    public TaskRepository() {

        tasks.put(1L, new Task(
                1L,
                "Préparer la présentation",
                "Créer les diapositives",
                TaskStatus.TODO));

        tasks.put(2L, new Task(
                2L,
                "Développer l'API",
                "Créer les endpoints",
                TaskStatus.IN_PROGRESS));
    }

    public List<Task> findAll() {
        return List.copyOf(tasks.values());
    }

    public Task findById(Long id) {
        return tasks.get(id);
    }

    public Task save(
            String title,
            String description,
            TaskStatus status) {
        Long id = nextId.getAndIncrement();

        Task task = new Task(
                id,
                title,
                description,
                status);

        tasks.put(id, task);

        return task;
    }

    public Task update(
            Long id,
            String title,
            String description,
            TaskStatus status) {
        return tasks.computeIfPresent(id, (key, oldTask) -> new Task(key, title, description, status));
    }
    public boolean delete(Long id) {
    return tasks.remove(id) != null;
}
}
