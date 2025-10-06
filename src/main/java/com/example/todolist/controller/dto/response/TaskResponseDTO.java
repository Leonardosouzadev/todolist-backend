package com.example.todolist.controller.dto.response;

import com.example.todolist.model.Task;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskResponseDTO {

    private Long id;
    private String task;
    private String category;
    private String description;
    private Boolean status;

    public TaskResponseDTO(String task, String category, String description, Boolean status) {
        this.task = task;
        this.category = category;
        this.description = description;
        this.status = status;
    }

    public TaskResponseDTO(Task task) {
        this.id = task.getId();
        this.task = task.getTask();
        this.category = task.getCategory();
        this.description = task.getDescription();
        this.status = task.getStatus();
    }


}
