package com.example.e2e.test.steps;

import com.example.demo.product.model.Product;
import com.example.e2e.rest.CategoryControllerFeign;
import com.example.e2e.test.steps.wrapper.ErrorResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CategorySteps extends CucumberBootstrap{
    @Autowired
    private CategoryControllerFeign categoryController;
    private List<Product> response;
    private ErrorResponse errorResponse;

    @When("get products request for a language {string}")
    public void getProductsForCategories(String language) throws JsonProcessingException {
        try {
            response = categoryController.getProductsByCategory(language);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("return the list of products")
    public void assertResponse(){
        assertFalse(response.isEmpty());
    }
}
