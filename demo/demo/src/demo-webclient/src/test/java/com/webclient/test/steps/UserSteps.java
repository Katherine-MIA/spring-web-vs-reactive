package com.webclient.test.steps;

import com.example.demo.user.model.User;
import com.webclient.SpringWebClientApp;
import com.webclient.webclientcontroller.UserClient;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@CucumberContextConfiguration
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = SpringWebClientApp.class
)
public class UserSteps {
    @Autowired
    private UserClient userClient;
    private ResponseEntity<User> response;
    private User user;

    @When("get user by id {long}")
    public void getUserById(Long id){
        response = userClient.getUserById(id.toString());
    }

    @Then("the user with that id is returned")
    public void checkReturnedEntity(){
        assertNotNull(response.getBody());
        assertEquals("Kana", response.getBody().getName());
    }
}
