
package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // Create User
    @PostMapping
    public User addUser(@RequestBody User user) {
        return repo.save(user);
    }

    // Get All Users
    @GetMapping
    public List<User> getUsers() {
        return repo.findAll();
    }
}
