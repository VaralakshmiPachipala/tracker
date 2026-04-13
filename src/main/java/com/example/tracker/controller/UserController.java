package com.example.tracker.controller;

import com.example.tracker.model.UserModel;
import com.example.tracker.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService service) {
        this.userService = service;
    }

    @PostMapping
    public UserModel createUser(@RequestBody UserModel user) {
        return this.userService.createUser(user);
    }

    @GetMapping("{id}")
    public  UserModel getUser(@PathVariable Long id) {
        return this.userService.getUser(id);
    }

    @GetMapping
    public List<UserModel> getAllUsers() {
        return this.userService.getAllUsers();
    }
}
