package com.example.demo.comment.service;

import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;
import com.example.demo.comment.repository.CommentRepository;
import com.example.demo.product.service.ProductServiceMain;
import com.example.demo.user.service.UserServiceMain;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CommentService implements CommentServiceMain {
    private final CommentRepository commentRepository;
    private final ProductServiceMain productService;
    private final UserServiceMain userService;
    private final CommentMapper commentMapper;

    public void create(CreateCommentDTO commentDTO) {
        validateMessage(commentDTO.getMessage());
        Comment comment = new Comment();
        updateReferences(commentDTO.getUserId(), commentDTO.getProductId(), comment);
        setParentComment(commentDTO.getCommentId(), comment);
        comment.setDateAdded(LocalDate.now());
        comment.setMessage(commentDTO.getMessage());
        commentRepository.save(comment);
    }

    private void validateMessage(String message){
        if(Objects.nonNull(message) && (message.isEmpty() || message.trim().isEmpty()))
            throw new IllegalArgumentException("message");
    }

    private void setParentComment(Long id, Comment comment) {
        if (Objects.nonNull(id))
            comment.setParentComment(findOne(id));
    }

    public void update(CommentDTO commentDTO, Long commentId) {
        validateMessage(commentDTO.getMessage());
        Comment comment = findOne(commentId);
        updateReferences(commentDTO.getUserId(), commentDTO.getProductId(), comment);
        setParentComment(commentDTO.getCommentId(), comment);
        commentMapper.updateCommentFromDTO(commentDTO, comment);
        commentRepository.save(comment);
    }

    private void updateReferences(Long userId, Long productId, Comment comment) {
        if (Objects.nonNull(userId))
            comment.setUser(userService.findOne(userId));
        if (Objects.nonNull(productId))
            comment.setProduct(productService.findOne(productId));
    }

    public void delete(Long id) {
        Comment comment = findOne(id);
        commentRepository.delete(comment);
    }

    public Comment findOne(Long id) {
        return commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment doesn't exist."));
    }
}
