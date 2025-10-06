package com.example.todolist.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "todolist")
@Getter
@Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String task;
    private String category;
    private String description;
    private Boolean status = false;

    public Task() {

    }

    public Task(String task, String category, String description) {
        this.task = task;
        this.category = category;
        this.description = description;
    }
}
