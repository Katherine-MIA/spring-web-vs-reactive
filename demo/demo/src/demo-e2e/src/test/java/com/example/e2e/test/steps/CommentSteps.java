package com.example.e2e.test.steps;

import com.example.demo.comment.controller.CommentDTO;
import com.example.demo.comment.controller.CreateCommentDTO;
import com.example.demo.comment.model.Comment;
import com.example.e2e.rest.CommentControllerFeign;
import com.example.e2e.test.steps.wrapper.ErrorResponse;
import com.example.e2e.test.util.JsonConverter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommentSteps extends CucumberBootstrap {
    private final JsonConverter jsonConverter = new JsonConverter();
    private final String DATA_FOLDER_PATH = "C:\\Users\\ioana.beraru\\Desktop\\Projects\\demo\\src\\demo-e2e\\src\\test\\java\\com\\example\\e2e\\test\\testData\\";
    @Autowired
    private CommentControllerFeign commentController;
    private ResponseEntity response;
    private CommentDTO commentDTO;
    private CreateCommentDTO createCommentDTO;
    private ErrorResponse errorResponse;

    @Given("create comment with user {long}, product {long}, parent comment {long}")
    public void setCreateCommentDTO(Long userId, Long productId, Long commentId) {
        if (commentId > 0)
            createCommentDTO = CreateCommentDTO.builder()
                    .userId(userId)
                    .productId(productId)
                    .commentId(commentId)
                    .message("Test Sub-comment")
                    .build();
        else createCommentDTO = CreateCommentDTO.builder()
                .message("Test Comment")
                .userId(userId)
                .productId(productId)
                .build();
    }

    @When("post request for comment")
    public void createComment() throws JsonProcessingException {
        try {
            response = commentController.createComment(createCommentDTO);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("created status and message returned for comment")
    public void assertSuccessfulResponse() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully added comment!", response.getBody());
    }

    @Given("create comment with empty message")
    public void invalidCreateCommentDTO() {
        createCommentDTO = CreateCommentDTO.builder()
                .message(" ")
                .userId(7L)
                .productId(7L)
                .build();
    }

    @Then("bad request status for comment")
    public void assertErrorResponse() {
        assertNotNull(errorResponse);
        assertEquals("BAD_REQUEST", errorResponse.getStatus());
        assertEquals("Invalid field message", errorResponse.getMessage());
    }

    @Then("not found status response for comment")
    public void assertNotFoundResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
    }

    @Then("not found response for user")
    public void assertUserNotFoundResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
        assertEquals("User doesn't exist.", errorResponse.getMessage());
    }

    @Given("update comment dto with valid data")
    public void validUpdateCommentDTO() throws IOException {
        commentDTO = jsonConverter.asObject(CommentDTO.class, DATA_FOLDER_PATH + "updateCommentData.json");
    }

    @When("put request for comment {long}")
    public void makeUpdateRequest(Long id) throws JsonProcessingException {
        try {
            response = commentController.updateComment(commentDTO, id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("accepted put request for comment is returned")
    public void asserSuccessfulUpdate() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully updated comment!", response.getBody());
    }

    @Given("update comment dto with empty message")
    public void setInvalidCommentDTO() {
        commentDTO = CommentDTO.builder()
                .message("")
                .build();
    }

    @When("get comment by id {long}")
    public void getCommentById(Long id) throws JsonProcessingException {
        try {
            response = commentController.getComment(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("the comment with id {long} is returned")
    public void retrieveComment(Long id) {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        Comment comment = (Comment) response.getBody();
        assertNotNull(comment);
        assertEquals(id, comment.getId());
    }

    @When("delete comment for id {long}")
    public void deleteExistentComment(Long id) throws JsonProcessingException {
        try {
            response = commentController.deleteComment(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("comment gets deleted")
    public void assertSuccessfulDeletion() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Comment deleted successfully!", response.getBody());
    }
}
