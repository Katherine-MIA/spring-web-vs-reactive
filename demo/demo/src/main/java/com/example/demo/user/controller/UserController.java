package com.example.demo.user.controller;

import com.example.demo.user.model.User;
import com.example.demo.user.service.UserServiceMain;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SuppressWarnings("unused")
@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceMain userService;

    @Operation(summary = "Create a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Created user",
                    content = @Content),
            @ApiResponse(
                    responseCode = "400",
                    description = "User cannot be null",
                    content = @Content
            ),
            @ApiResponse(responseCode = "500",
                    description = "Could not save user",
                    content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<String> createUser(@Valid @RequestBody CreateUserDTO userDTO) {
        userService.create(userDTO);
        return new ResponseEntity<>("User created.", HttpStatus.CREATED);
    }

    @Operation(summary = "Update user by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Updated user",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not update user",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserDTO userDTO, @PathVariable Long id) {
        userService.update(userDTO, id);
        return new ResponseEntity<>("User updated", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Delete user by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Deleted the user"),
            @ApiResponse(responseCode = "404",
            description = "User not found",
            content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not delete user",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return new ResponseEntity<>("User deleted successfully!", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get user by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found user.",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = User.class))}),
            @ApiResponse(responseCode = "404",
                    description = "User not found.",
                    content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = userService.findOne(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}
