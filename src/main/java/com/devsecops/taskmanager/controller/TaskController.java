package com.devsecops.taskmanager.controller;

import com.devsecops.taskmanager.dto.TaskRequest;
import com.devsecops.taskmanager.entity.Task;
import com.devsecops.taskmanager.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET : afficher toutes les tâches
    @GetMapping
    public ResponseEntity<List<Task>> getAll() {

        return ResponseEntity.ok(taskService.getAll());
    }

    // GET : afficher une tâche par ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {

        return ResponseEntity.ok(taskService.getById(id));
        //addd
    }

    // POST : ajouter une tâche
    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody TaskRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(taskService.create(request));
    }

    // PUT : modifier une tâche
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request) {

        return ResponseEntity.ok(
                taskService.update(id, request)
        );
    }

    // DELETE : supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        taskService.delete(id);

        return ResponseEntity.noContent().build();
    }
}