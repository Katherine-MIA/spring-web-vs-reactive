package com.example.demo.comment.service;

import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;

public interface CommentServiceMain {
    void create(CreateCommentDTO commentDTO);
    void update(CommentDTO commentDTO, Long commentId);
    void delete(Long id);
    Comment findOne(Long id);

}
