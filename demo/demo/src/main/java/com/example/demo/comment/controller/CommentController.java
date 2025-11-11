package com.example.demo.comment.controller;

import com.example.demo.comment.model.Comment;
import com.example.demo.comment.service.CommentServiceMain;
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
@RequestMapping("comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentServiceMain commentService;

    @Operation(summary = "Create a comment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Created comment",
                    content = @Content),
            @ApiResponse(
                    responseCode = "400",
                    description = "Comment cannot be null",
                    content = @Content
            ),
            @ApiResponse(responseCode = "500",
                    description = "Could not save comment",
                    content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<String> createComment(@Valid @RequestBody CreateCommentDTO commentDTO) {
        commentService.create(commentDTO);
        return new ResponseEntity<>("Successfully added comment!", HttpStatus.CREATED);
    }

    @Operation(summary = "Update comment by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Updated comment",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Comment not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not update comment",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<String> updateComment(@RequestBody CommentDTO commentDTO, @PathVariable Long id) {
        commentService.update(commentDTO, id);
        return new ResponseEntity<>("Successfully updated comment!", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Delete comment by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Deleted the comment"),
            @ApiResponse(responseCode = "404",
                    description = "Comment not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not delete comment",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(@PathVariable Long id) {
        commentService.delete(id);
        return new ResponseEntity<>("Comment deleted successfully!", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get comment by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found comment",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Comment not found.",
                    content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getComment(@PathVariable Long id) {
        Comment comment = commentService.findOne(id);
        return new ResponseEntity<>(comment, HttpStatus.OK);
    }
}
