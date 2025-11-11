package com.example.demo.controllerlayer;

import com.example.demo.comment.controller.CommentController;
import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;
import com.example.demo.comment.service.CommentServiceMain;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CommentController.class)
class CommentControllerTest {
    private static final String MESSAGE = "Test Comment.";
    private static final Long USER_ID = 1L;
    private static final Long PRODUCT_ID = 1L;
    private static final Long PARENT_COMMENT_ID = 1L;
    private static final String URI = "/comment/";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private CommentServiceMain service;

    @Test
    void createCommentTest() throws Exception{
        CreateCommentDTO commentDTO = CreateCommentDTO.builder()
                .userId(USER_ID)
                .productId(PRODUCT_ID)
                .message(MESSAGE)
                .build();
        mockMvc.perform(post(URI)
                        .content(JsonConverter.asJsonString(commentDTO))
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void updateCommentOnAllFields() throws Exception{
        CommentDTO commentDTO = CommentDTO.builder()
                .userId(USER_ID)
                .productId(PRODUCT_ID)
                .commentId(PARENT_COMMENT_ID)
                .message(MESSAGE)
                .build();
        mockMvc.perform(put(URI+ "{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(commentDTO)))
                .andDo(print())
                .andExpect(status().isAccepted());
    }

    @Test
    void updateCommentNullRequestBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.put(URI+ "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is4xxClientError());
        verify(service, never()).update(any(CommentDTO.class),eq(1L));
    }

    @Test
    void deleteComment() throws Exception{
        mockMvc.perform(delete(URI + "{id}",1))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(service, times(1)).delete(1L);
    }

    @Test
    void getCommentForExistingId() throws Exception{
        Comment comment = new Comment();
        comment.setMessage(MESSAGE);
        when(service.findOne(anyLong())).thenReturn(comment);
        this.mockMvc.perform(get(URI + "{id}",1L))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(MESSAGE));
    }

    @Test
    void getCommentForNonExistingId() throws Exception{
        String errorMessage = "Comment doesn't exist.";
        when(service.findOne(anyLong())).thenThrow(new EntityNotFoundException(errorMessage));
        this.mockMvc.perform(get(URI + "0"))
                .andDo(print())
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value(errorMessage));
    }

}
