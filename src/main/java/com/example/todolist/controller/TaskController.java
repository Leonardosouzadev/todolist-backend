package com.example.todolist.controller;

import com.example.todolist.controller.dto.request.TaskRequestDTO;
import com.example.todolist.controller.dto.response.TaskResponseDTO;
import com.example.todolist.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
@CrossOrigin("*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create")
    public TaskResponseDTO create(@RequestBody TaskRequestDTO request) {
        TaskResponseDTO response = taskService.create(request);
        return response;
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<TaskResponseDTO> deleteById(@PathVariable Long id) {
        TaskResponseDTO response = taskService.deleteById(id);
        if (response == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TaskResponseDTO> updateById(@PathVariable Long id, @RequestBody TaskRequestDTO request) {
        TaskResponseDTO response = taskService.updateById(id, request);
        if (response == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<TaskResponseDTO> statusById(@PathVariable Long id) {
        TaskResponseDTO response = taskService.statusById(id);
        if (response == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }


    @GetMapping("/id/{id}")
    public ResponseEntity<TaskResponseDTO> findById(@PathVariable Long id) {
        TaskResponseDTO response = taskService.findById(id);
        if (response == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<TaskResponseDTO>> findAll() {
        List<TaskResponseDTO> response = taskService.findAll();

        if (response == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }
}
