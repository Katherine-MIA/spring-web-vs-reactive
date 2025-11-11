package com.example.e2e.test.steps;

import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
import com.example.e2e.rest.ProductPriceControllerFeign;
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

public class ProductPriceSteps extends CucumberBootstrap {
    private final JsonConverter jsonConverter = new JsonConverter();
    private final String DATA_FOLDER_PATH = "C:\\Users\\ioana.beraru\\Desktop\\Projects\\demo\\src\\demo-e2e\\src\\test\\java\\com\\example\\e2e\\test\\testData\\";
    @Autowired
    private ProductPriceControllerFeign productPriceController;
    private ResponseEntity response;
    private ProductPriceDTO productPriceDTO;
    private CreateProductPriceDTO createProductPriceDTO;
    private ErrorResponse errorResponse;

    @Given("create product price with seller {long}, product {long}")
    public void setCreateProductPriceDTO(Long sellerId, Long productId) {
        createProductPriceDTO = CreateProductPriceDTO.builder()
                .sellerId(sellerId)
                .productId(productId)
                .price(300.00)
                .build();
    }

    @When("post request for product price")
    public void createProductPrice() throws JsonProcessingException {
        try {
            response = productPriceController.createProductPrice(createProductPriceDTO);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("created status and message returned for product price")
    public void assertSuccessfulResponse() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully added product price.", response.getBody());
    }

    @Given("create product price with negative price")
    public void invalidProductPriceDTO() {
        createProductPriceDTO = CreateProductPriceDTO.builder()
                .price(-300.00)
                .sellerId(2L)
                .productId(7L)
                .build();
    }

    @Then("bad request status for product price")
    public void assertErrorResponse() {
        assertNotNull(errorResponse);
        assertEquals("BAD_REQUEST", errorResponse.getStatus());
        assertEquals("Invalid field price", errorResponse.getMessage());
    }

    @Then("not found status response for product price")
    public void assertNotFoundResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
    }

    @Given("update product price dto with valid data")
    public void validUpdateProductPriceDTO() throws IOException {
        productPriceDTO = jsonConverter.asObject(ProductPriceDTO.class, DATA_FOLDER_PATH + "updateProductPriceData.json");
    }

    @When("put request for product price {long}")
    public void makeUpdateRequest(Long id) throws JsonProcessingException {
        try {
            response = productPriceController.updateProductPrice(productPriceDTO, id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("accepted put request for product price is returned")
    public void asserSuccessfulUpdate() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully updated product price.", response.getBody());
    }

    @Given("update product price dto with negative price")
    public void setInvalidProductPriceDTO() {
        productPriceDTO = ProductPriceDTO.builder()
                .price(-300.00)
                .build();
    }

    @When("get product price by id {long}")
    public void getProductPriceById(Long id) throws JsonProcessingException {
        try {
            response = productPriceController.getProductPrice(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("the product price with id {long} is returned")
    public void retrieveProductPrice(Long id) {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        ProductPrice productPrice = (ProductPrice) response.getBody();
        assertNotNull(productPrice);
        assertEquals(id, productPrice.getId());
    }

    @When("delete product price for id {long}")
    public void deleteExistentProductPrice(Long id) throws JsonProcessingException {
        try {
            response = productPriceController.deleteProductPrice(id);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("product price gets deleted")
    public void assertSuccessfulDeletion() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully deleted product price.", response.getBody());
    }
}
