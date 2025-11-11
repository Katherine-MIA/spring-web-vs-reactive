package com.example.e2e.rest;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

//${demo-e2e.service.e2e.client-name}
@PropertySource("classpath:application-local.yaml")
@FeignClient(name = "user", url = "localhost:8080")
public interface UserControllerFeign {
    @GetMapping("/user/{id}")
    ResponseEntity<User> getUser(@PathVariable("id") Long id);

    @DeleteMapping("/user/{id}")
    ResponseEntity<String> deleteUser(@PathVariable("id") Long id);

    @PostMapping("/user/")
    ResponseEntity<String> createUser(@RequestBody CreateUserDTO userDTO);

    @PutMapping("/user/{id}")
    ResponseEntity<String> updateUser(@RequestBody UserDTO userDTO, @PathVariable("id") Long id);
}
