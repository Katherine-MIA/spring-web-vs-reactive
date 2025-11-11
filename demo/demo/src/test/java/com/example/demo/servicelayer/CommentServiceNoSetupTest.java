package com.example.demo.servicelayer;

import com.example.demo.comment.repository.CommentRepository;
import com.example.demo.comment.service.CommentService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CommentServiceNoSetupTest {
    @InjectMocks
    private CommentService commentService;
    @Mock
    private CommentRepository commentRepository;

    @Test
    void deleteNonexistentComment(){
        assertThrows(EntityNotFoundException.class, () -> commentService.delete(null));
        verify(commentRepository, never()).delete(null);
    }

    @Test
    void findNonexistentComment(){
        assertThrows(EntityNotFoundException.class, ()->commentService.findOne(null));
    }
}
