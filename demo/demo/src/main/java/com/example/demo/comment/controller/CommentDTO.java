package com.example.demo.comment.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    private Long userId;
    private Long productId;
    private String message;
    private Long commentId;
}
