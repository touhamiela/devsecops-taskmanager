package com.devsecops.taskmanager.service;

import com.devsecops.taskmanager.dto.TaskRequest;
import com.devsecops.taskmanager.entity.Task;
import com.devsecops.taskmanager.entity.TaskStatus;
import com.devsecops.taskmanager.exception.ResourceNotFoundException;
import com.devsecops.taskmanager.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE : ajouter une tâche
    public Task create(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle().trim());
        task.setDescription(request.getDescription());

        task.setStatus(
                request.getStatus() == null
                        ? TaskStatus.TODO
                        : request.getStatus()
        );

        return taskRepository.save(task);
    }

    // READ : afficher toutes les tâches
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    // READ : afficher une tâche par ID
    public Task getById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tâche introuvable avec ID : " + id
                        )
                );
    }

    // UPDATE : modifier une tâche
    public Task update(Long id, TaskRequest request) {

        Task task = getById(id);

        task.setTitle(request.getTitle().trim());
        task.setDescription(request.getDescription());

        task.setStatus(
                request.getStatus() == null
                        ? TaskStatus.TODO
                        : request.getStatus()
        );

        return taskRepository.save(task);
    }

    // DELETE : supprimer une tâche
    public void delete(Long id) {

        Task task = getById(id);

        taskRepository.delete(task);
    }
}