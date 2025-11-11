package com.example.demo.servicelayer;

import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;
import com.example.demo.comment.repository.CommentRepository;
import com.example.demo.comment.service.CommentMapper;
import com.example.demo.comment.service.CommentService;
import com.example.demo.product.model.Product;
import com.example.demo.product.service.ProductServiceMain;
import com.example.demo.user.model.User;
import com.example.demo.user.service.UserServiceMain;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doCallRealMethod;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {
    private User user;
    private Product product;
    @InjectMocks
    private CommentService commentService;
    @Mock
    private CommentRepository commentRepository;
    @Mock
    private ProductServiceMain productService;
    @Mock
    private UserServiceMain userService;
    @Spy
    private CommentMapper commentMapper = Mappers.getMapper(CommentMapper.class);
    @Captor
    private ArgumentCaptor<Comment> commentCaptor;

    @BeforeEach
    void setup() {
        this.user = new User();
        user.setName("Default");
        when(userService.findOne(anyLong())).thenReturn(user);
        this.product = new Product();
        product.setName("Default");
        when(productService.findOne(anyLong())).thenReturn(product);
    }

    @Test
    void createValidCommentWithoutParent() {
        user.setName("Boris");
        product.setName("Water");
        CreateCommentDTO commentDTO = CreateCommentDTO.builder()
                .userId(1L)
                .productId(1L)
                .message("Meh...").build();
        commentService.create(commentDTO);
        verify(commentRepository).save(commentCaptor.capture());
        Comment comment = commentCaptor.getValue();
        assertEquals(commentDTO.getMessage(), comment.getMessage());
        assertEquals(user.getName(), comment.getUser().getName());
        assertEquals(product.getName(), comment.getProduct().getName());
        assertNotNull(comment.getDateAdded());
    }

    @Test
    void addACommentToParent() {
        Comment comment = new Comment();
        Optional<Comment> optionalComment = Optional.of(comment);
        comment.setMessage("Parent comment.");
        CreateCommentDTO commentDTO = CreateCommentDTO.builder()
                .message("Another comment.")
                .commentId(1L)
                .productId(1L)
                .userId(1L)
                .build();
        doReturn(optionalComment).when(commentRepository).findById(anyLong());
        commentService.create(commentDTO);
        verify(commentRepository).save(commentCaptor.capture());
        Comment resultComment = commentCaptor.getValue();
        assertEquals(comment, resultComment.getParentComment());
        assertEquals(user, resultComment.getUser());
        assertEquals(product, resultComment.getProduct());
        assertEquals(commentDTO.getMessage(), resultComment.getMessage());
        assertNotNull(resultComment.getDateAdded());
    }

    @Test
    void updateCommentReferences() {
        CommentDTO commentDTO = CommentDTO.builder()
                .userId(1L)
                .productId(1L)
                .build();
        Comment comment = new Comment();
        comment.setMessage("A message.");
        comment.setUser(new User());
        comment.setProduct(new Product());
        Optional<Comment> optionalComment = Optional.of(comment);
        doReturn(optionalComment).when(commentRepository).findById(anyLong());
        doCallRealMethod().when(commentMapper).updateCommentFromDTO(commentDTO, comment);
        commentService.update(commentDTO, 1L);
        verify(commentRepository).save(commentCaptor.capture());
        Comment resultComment = commentCaptor.getValue();
        assertEquals(user, resultComment.getUser());
        assertEquals(product, resultComment.getProduct());
        assertEquals(comment.getMessage(), resultComment.getMessage());
    }

    @Test
    void updateParentComment() {
        CommentDTO commentDTO = CommentDTO.builder()
                .productId(1L)
                .userId(1L)
                .commentId(1L)
                .build();
        Comment comment = new Comment();
        Comment parentComment = new Comment();
        parentComment.setMessage("Parent Comment");
        Optional<Comment> optionalParentComment = Optional.of(parentComment);
        Optional<Comment> optionalComment = Optional.of(comment);
        doCallRealMethod().when(commentMapper).updateCommentFromDTO(commentDTO, comment);
        when(commentRepository.findById(anyLong())).thenReturn(optionalComment).thenReturn(optionalParentComment);
        commentService.update(commentDTO, 1L);
        verify(commentRepository).save(commentCaptor.capture());
        Comment resultComment = commentCaptor.getValue();
        assertEquals(parentComment.getMessage(), resultComment.getParentComment().getMessage());
    }
}
