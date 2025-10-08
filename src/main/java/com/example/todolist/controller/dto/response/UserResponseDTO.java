package com.example.todolist.controller.dto.response;

import com.example.todolist.model.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;

    public UserResponseDTO(String name, String email, String password) {
    }

    public UserResponseDTO(User user) {
    }
}
