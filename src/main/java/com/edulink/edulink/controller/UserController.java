package com.edulink.edulink.controller;

import com.edulink.edulink.dto.UserDTO;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    private UserDTO convertToDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public UserDTO createUser(@Valid @RequestBody User user){
        User savedUser = userService.createUser(user);
        return convertToDTO(savedUser);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<UserDTO> getAllUsers(){
        return userService.getAllUsers()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public Optional<UserDTO> getUserById(@PathVariable Long id){
        return userService.getUserById(id).map(this::convertToDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/email/{email}")
    public Optional<UserDTO> getUserByEmail(@PathVariable String email){
        return userService.getUserByEmail(email).map(this::convertToDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/instructors")
    public List<UserDTO> getAllInstructors(){
        return userService.getAllInstructors()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}
