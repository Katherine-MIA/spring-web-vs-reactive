package com.example.demo.comment.controller;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CreateCommentDTO {
    @NonNull
    private Long userId;
    @NonNull
    private Long productId;
    @NonNull
    private String message;
    private Long commentId;
}
