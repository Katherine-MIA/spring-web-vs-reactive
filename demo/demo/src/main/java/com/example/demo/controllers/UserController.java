package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.services.UserService;
import com.example.demo.utils.modelDTOs.UserDTO;

@RestController
@RequestMapping("user")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> createUser(@RequestBody UserDTO userDTO){
       return userService.createUser(userDTO) ?
               new ResponseEntity<String>("Successfully added user!", HttpStatus.CREATED) :
               new ResponseEntity<String>("Could not add user!", HttpStatus.BAD_REQUEST);
    }
}
