package com.example.todolist.controller.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequestDTO {

    private String task;
    private String category;
    private String description;

    public TaskRequestDTO(String task, String category, String description) {
        this.task = task;
        this.category = category;
        this.description = description;
    }
}
