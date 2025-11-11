package com.example.demo.comment.repository;

import com.example.demo.comment.model.Comment;
import org.springframework.data.repository.CrudRepository;


public interface CommentRepository extends CrudRepository<Comment, Long> {
}
