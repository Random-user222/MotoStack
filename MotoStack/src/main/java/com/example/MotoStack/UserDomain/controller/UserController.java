package com.example.MotoStack.UserDomain.controller;

import com.example.MotoStack.UserDomain.dto.UserRequestDTO;
import com.example.MotoStack.UserDomain.dto.UserResponseDTO;
import com.example.MotoStack.UserDomain.dto.UserUpdateDTO;
import com.example.MotoStack.UserDomain.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "https://localhost:8080", originPatterns = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponseDTO createUser (@Valid @RequestBody UserRequestDTO userRequestDTO){
        return userService.createUser(userRequestDTO);
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable Long id ,@Valid @RequestBody UserUpdateDTO userUpdateDTO){
        return userService.updateUser(id, userUpdateDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }
}
