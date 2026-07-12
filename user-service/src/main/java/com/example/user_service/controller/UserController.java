package com.example.user_service.controller;


import com.example.user_service.dto.LoginDTO;
import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.model.User;
import com.example.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.user.dto.UserRequest;
//import com.ecommerce.user.dto.UserResponse;
//import com.ecommerce.user.service.UserService;
//import com.example.user_service.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;


    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        logger.info("Received fetch all users request");
        List<UserResponse> users = userService.fetchAllUsers();
        logger.info("Returning {} users", users.size());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserBy(@PathVariable String id){
        logger.info("Received fetch user by id request for id={}", id);
        return userService.getUserById(id)
                .map(user -> {
                    logger.info("Returning user details for id={}", id);
                    return ResponseEntity.ok(user);
                })
                .orElseGet(() -> {
                    logger.warn("User not found for id={}", id);
                    return ResponseEntity.notFound().build();
                });
    }

//    to create new user , register their details in db
    @PostMapping("/users/register")
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        logger.info("Received create user request for email={}", userRequest.getEmail());
        userService.addUser(userRequest);
        logger.info("User created successfully for email={}", userRequest.getEmail());
        return ResponseEntity.created(URI.create("/users")).build();
    }

//   login User
//    data ; { user_id (email or user-name)  , user password }
    @PostMapping("/users/login")
    public ResponseEntity<UserResponse> login(@RequestBody LoginDTO loginDTO){
        logger.info("Received login request for email={}", loginDTO.getUserID());
        UserResponse user = userService.loginUser(loginDTO);
        if(user == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

}
