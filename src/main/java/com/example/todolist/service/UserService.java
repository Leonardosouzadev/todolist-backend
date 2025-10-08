package com.example.todolist.service;

import com.example.todolist.controller.dto.request.UserRequestDTO;
import com.example.todolist.controller.dto.response.UserResponseDTO;
import com.example.todolist.model.User;
import com.example.todolist.repository.TaskRepository;
import com.example.todolist.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository  = userRepository;
    }

    public UserResponseDTO create(UserRequestDTO request) {
        User user = new User(request.getName(), request.getEmail(), request.getPassword());
        User newuser = userRepository.save(user);
        return new UserResponseDTO(newuser.getName(), newuser.getEmail(), newuser.getPassword());
    }

    public List<UserResponseDTO> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDTO::new)
                .toList();
    }

    public UserResponseDTO findById(Long id) {
        return userRepository.findById(id)
                .map(UserResponseDTO::new)
                .orElse(null);
    }

    public UserResponseDTO update(Long id, UserRequestDTO request) {
        return userRepository.findById(id).map(user -> {
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPassword(request.getPassword());
            userRepository.save(user);
            return new UserResponseDTO(user);
        }).orElse(null);
    }

    public boolean delete(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
