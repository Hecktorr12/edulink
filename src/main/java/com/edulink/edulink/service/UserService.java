package com.edulink.edulink.service;

import com.edulink.edulink.enums.Role;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findByEnabledTrue();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findByIdAndEnabledTrue(id);
    }

    public Optional<User> getUserByEmail(String email){
        return userRepository.findByEmail(email)
                .filter(User::isEnabled);
    }

    public void disableUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(false);
        userRepository.save(user);
    }

    public void enableUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(true);
        userRepository.save(user);
    }

    public List<User> getAllInstructors(){
        return userRepository.findByEnabledTrue()
                .stream()
                .filter(user -> user.getRole() == Role.ROLE_INSTRUCTOR)
                .toList();
    }
}
