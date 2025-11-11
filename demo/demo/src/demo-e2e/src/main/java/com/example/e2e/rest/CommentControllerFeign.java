package com.example.e2e.rest;

import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@PropertySource("classpath:application-local.yaml")
@FeignClient(name = "comment", url = "localhost:8080")
public interface CommentControllerFeign {
    @GetMapping("/comment/{id}")
    ResponseEntity<Comment> getComment(@PathVariable("id") Long id);

    @DeleteMapping("/comment/{id}")
    ResponseEntity<String> deleteComment(@PathVariable("id") Long id);

    @PostMapping("/comment/")
    ResponseEntity<String> createComment(@RequestBody CreateCommentDTO commentDTO);

    @PutMapping("/comment/{id}")
    ResponseEntity<String> updateComment(@RequestBody CommentDTO commentDTO, @PathVariable("id") Long id);
}
