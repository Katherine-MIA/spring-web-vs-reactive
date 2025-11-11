package com.example.e2e.test.steps;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import com.example.e2e.rest.UserControllerFeign;
import com.example.e2e.test.steps.wrapper.ErrorResponse;
import com.example.e2e.test.util.JsonConverter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@Slf4j
public class UserSteps extends CucumberBootstrap {
    private final JsonConverter jsonConverter = new JsonConverter();
    private final String DATA_FOLDER_PATH = "C:\\Users\\ioana.beraru\\Desktop\\Projects\\demo\\src\\demo-e2e\\src\\test\\java\\com\\example\\e2e\\test\\testData\\";
    @Autowired
    private UserControllerFeign userController;
    private ResponseEntity response;
    private UserDTO userDTO;
    private CreateUserDTO createUserDTO;
    private ErrorResponse errorResponse;

    @When("get user by id")
    public void getUserById() {
        try {
            response = userController.getUser(3L);
        } catch (Exception e) {
            response = new ResponseEntity<String>(HttpStatus.NOT_FOUND);
        }
    }

    @Then("the user with that id is returned")
    public void retrieveUser() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        User user = (User) response.getBody();
        assertNotNull(user);
        assertEquals("Kana", user.getName());
    }

    @When("get user by invalid id")
    public void getUserByInvalidId() {
        try {
            response = userController.getUser(0L);
        } catch (Exception e) {
            response = new ResponseEntity<String>(HttpStatus.NOT_FOUND);
        }
    }

    @Then("an exception is returned")
    public void checkErrorResponse() {
        assertTrue(response.getStatusCode().isError());
    }

    @Given("create user request DTO")
    public void setCreateUserDTO() throws IOException {
        createUserDTO = CreateUserDTO.builder()
                .name("Test User")
                .email("testuser@mail.com")
                .build();
    }

    @When("post request for user")
    public void createUser() throws JsonProcessingException {
        try {
            response = userController.createUser(createUserDTO);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("created status code is returned")
    public void assertSuccessfulResponse() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("User created.", response.getBody());
    }

    @Given("empty create user dto")
    public void invalidCreateUserDTO() {
        createUserDTO = CreateUserDTO.builder().name(" ").email(" ").build();
    }

    @Then("error status is returned")
    public void assertErrorResponse() {
        assertNotNull(errorResponse);
        assertEquals("BAD_REQUEST", errorResponse.getStatus());
        assertEquals("Invalid field name", errorResponse.getMessage());
    }

    @Given("update dto with valid data")
    public void validUpdateUserDTO() throws IOException {
        userDTO = jsonConverter.asObject(UserDTO.class, DATA_FOLDER_PATH + "updateUserData.json");
    }

    @When("put request for user")
    public void makeUpdateRequest() throws JsonProcessingException {
        try {
            response = userController.updateUser(userDTO, 8L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("accepted status is returned")
    public void asserSuccessfulUpdate() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("User updated", response.getBody());
    }

    @Given("update dto with invalid data")
    public void setInvalidUserDTO() {
        userDTO = UserDTO.builder()
                .name("").build();
    }

    @When("delete user for valid id")
    public void deleteExistentUser() throws JsonProcessingException {
        try {
            response = userController.deleteUser(8L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("user gets deleted")
    public void assertSuccessfulDeletion() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("User deleted successfully!", response.getBody());
    }

    @When("delete user for invalid id")
    public void deleteNonexistentUser() throws JsonProcessingException {
        try {
            response = userController.deleteUser(0L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("not found status is returned")
    public void assertNotFoundUserResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
    }
}
