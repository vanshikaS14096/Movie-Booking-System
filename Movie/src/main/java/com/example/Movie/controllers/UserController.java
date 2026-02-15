package com.example.Movie.controllers;

import com.example.Movie.service.UserService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public User save(@RequestBody User user){
        return userService.saveUser(user);
    }

    @GetMapping
    public List<User> all(){
        return userService.getUsers();
    }
}

