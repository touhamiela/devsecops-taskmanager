package com.devsecops.taskmanager.service;

import com.devsecops.taskmanager.dto.TaskRequest;
import com.devsecops.taskmanager.entity.Task;
import com.devsecops.taskmanager.entity.TaskStatus;
import com.devsecops.taskmanager.exception.ResourceNotFoundException;
import com.devsecops.taskmanager.repository.TaskRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task task;
    private TaskRequest request;

    @BeforeEach
    void setUp() {

        task = new Task();
        task.setTitle("Test DevSecOps");
        task.setDescription("Description test");
        task.setStatus(TaskStatus.TODO);

        request = new TaskRequest();
        request.setTitle("Test DevSecOps");
        request.setDescription("Description test");
        request.setStatus(TaskStatus.TODO);
    }

    @Test
    void createTaskTest() {

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task result = taskService.create(request);

        assertNotNull(result);
        assertEquals("Test DevSecOps", result.getTitle());

        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void getAllTasksTest() {

        when(taskRepository.findAll()).thenReturn(List.of(task));

        List<Task> result = taskService.getAll();

        assertEquals(1, result.size());

        verify(taskRepository).findAll();
    }

    @Test
    void getTaskByIdTest() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        Task result = taskService.getById(1L);

        assertEquals("Test DevSecOps", result.getTitle());
    }

    @Test
    void updateTaskTest() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        request.setTitle("Titre modifié");

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task result = taskService.update(1L, request);

        assertEquals("Titre modifié", result.getTitle());

        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void deleteTaskTest() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.delete(1L);

        verify(taskRepository).delete(task);
    }

    @Test
    void getTaskByIdNotFoundTest() {

        when(taskRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.getById(99L)
        );
    }
}