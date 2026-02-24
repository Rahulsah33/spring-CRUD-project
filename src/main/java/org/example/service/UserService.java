package org.example.service;

import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserRepository userRepository;

    public void addUser(String name) {
        userRepository.save(name);



    }

    public List<String> getAllUsers() {
        return userRepository.findAll();
    }
}
