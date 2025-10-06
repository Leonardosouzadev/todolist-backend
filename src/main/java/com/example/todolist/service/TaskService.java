package com.example.todolist.service;

import com.example.todolist.controller.dto.request.TaskRequestDTO;
import com.example.todolist.controller.dto.response.TaskResponseDTO;
import com.example.todolist.model.Task;
import com.example.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO create(TaskRequestDTO request) {
        Task task = new Task(request.getTask(), request.getCategory(), request.getDescription());
        Task newTask = taskRepository.save(task);
        return new TaskResponseDTO(newTask.getTask(), newTask.getCategory(),newTask.getDescription(), newTask.getStatus());
    }

    public TaskResponseDTO deleteById(Long id) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        Task task = optionalTask.get();
        taskRepository.deleteById(task.getId());
        return new TaskResponseDTO(task.getTask(), task.getCategory(), task.getDescription(), task.getStatus());
    }

    public TaskResponseDTO updateById(Long id, TaskRequestDTO request) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            return null;
        }
        Task task = optionalTask.get();
        if (request.getTask() != null && !request.getTask().isBlank()) {
            task.setTask(request.getTask());
        }
        if (request.getCategory() != null && !request.getCategory().isBlank()) {
            task.setCategory(request.getCategory());
        }
        if (request.getDescription() != null && !request.getDescription().isBlank()) {
            task.setDescription(request.getDescription());
        }
        taskRepository.save(task);

        return new TaskResponseDTO(task.getTask(), task.getCategory(), task.getDescription(), task.getStatus());
    }

    public TaskResponseDTO statusById(Long id) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        Task task = optionalTask.get();
        if (task.getStatus()==false) {
            task.setStatus(true);
        } else {
            task.setStatus(false);
        }
        taskRepository.save(task);
        return new TaskResponseDTO(task.getTask(), task.getCategory(), task.getDescription(), task.getStatus());
    }

    public TaskResponseDTO findById(Long id) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        Task task = optionalTask.get();
        return new TaskResponseDTO(task.getTask(), task.getCategory(), task.getDescription(), task.getStatus());
    }

    public List<TaskResponseDTO> findAll() {
        List<Task> tasks = taskRepository.findAll();

        return tasks.stream()
                .map(TaskResponseDTO::new)
                .toList();
    }

}
