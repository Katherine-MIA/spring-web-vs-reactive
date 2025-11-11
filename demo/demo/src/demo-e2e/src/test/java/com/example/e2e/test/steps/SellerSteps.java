package com.example.e2e.test.steps;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import com.example.e2e.rest.ProductControllerFeign;
import com.example.e2e.rest.SellerControllerFeign;
import com.example.e2e.test.steps.wrapper.ErrorResponse;
import com.example.e2e.test.util.JsonConverter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SellerSteps extends CucumberBootstrap{
    private final JsonConverter jsonConverter = new JsonConverter();
    private final String DATA_FOLDER_PATH = "C:\\Users\\ioana.beraru\\Desktop\\Projects\\demo\\src\\demo-e2e\\src\\test\\java\\com\\example\\e2e\\test\\testData\\";
    @Autowired
    private SellerControllerFeign sellerController;
    private ResponseEntity response;
    private SellerDTO sellerDTO;
    private CreateSellerDTO createSellerDTO;
    private ErrorResponse errorResponse;

    @Given("create seller request DTO")
    public void setCreateSellerDTO() throws IOException {
        createSellerDTO = CreateSellerDTO.builder()
                .name("Test Seller")
                .email("testseller@mail.com")
                .location("Test Location")
                .build();
    }

    @When("post request for seller")
    public void createSeller() throws JsonProcessingException {
        try {
            response = sellerController.createSeller(createSellerDTO);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("created status and message returned for seller")
    public void assertSuccessfulResponse() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully added seller.", response.getBody());
    }

    @Given("empty create seller dto")
    public void invalidCreateSellerDTO() {
        createSellerDTO = CreateSellerDTO.builder()
                .name(" ")
                .email("")
                .location("")
                .build();
    }

    @Then("bad request status for seller")
    public void assertErrorResponse() {
        assertNotNull(errorResponse);
        assertEquals("BAD_REQUEST", errorResponse.getStatus());
        assertEquals("Invalid field name", errorResponse.getMessage());
    }

    @Given("update seller dto with valid data")
    public void validUpdateSellerDTO() throws IOException {
        sellerDTO = jsonConverter.asObject(SellerDTO.class, DATA_FOLDER_PATH + "updateSellerData.json");
    }

    @When("put request for seller")
    public void makeUpdateRequest() throws JsonProcessingException {
        try {
            response = sellerController.updateSeller(sellerDTO, 1L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("accepted put request for seller is returned")
    public void asserSuccessfulUpdate() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully updated seller.", response.getBody());
    }

    @Given("update seller dto with invalid data")
    public void setInvalidSellerDTO() {
        sellerDTO = SellerDTO.builder()
                .name("")
                .build();
    }

    @When("get seller by id")
    public void getSellerById() throws JsonProcessingException {
        try {
            response = sellerController.getSeller(1L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("the seller with that id is returned")
    public void retrieveSeller() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        Seller seller = (Seller) response.getBody();
        assertNotNull(seller);
        assertEquals("Test Seller", seller.getName());
        assertEquals("TestSeller@mail.com", seller.getEmail());
        assertEquals("France", seller.getLocation());
    }

    @When("get seller by invalid id")
    public void getSellerByInvalidId() {
        try {
            response = sellerController.getSeller(0L);
        } catch (Exception e) {
            response = new ResponseEntity<String>(HttpStatus.NOT_FOUND);
        }
    }

    @Then("not found status is returned for seller")
    public void checkErrorResponse() {
        assertTrue(response.getStatusCode().isError());
    }

    @When("delete seller for valid {long}")
    public void deleteExistentSeller(Long id) throws JsonProcessingException {
        try {
            response = sellerController.deleteSeller(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("seller gets deleted")
    public void assertSuccessfulDeletion() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully deleted seller.", response.getBody());
    }

    @When("delete seller for invalid {long}")
    public void deleteNonexistentSeller(Long id) throws JsonProcessingException {
        try {
            response = sellerController.deleteSeller(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("not found seller status is returned")
    public void assertNotFoundSellerResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
    }
}
