package com.example.e2e.test.steps;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
import com.example.demo.product.model.characteristics.BookCharacteristics;
import com.example.demo.product.model.characteristics.Characteristics;
import com.example.e2e.rest.ProductControllerFeign;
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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class ProductSteps extends CucumberBootstrap {
    private final JsonConverter jsonConverter = new JsonConverter();
    private final String DATA_FOLDER_PATH = "C:\\Users\\ioana.beraru\\Desktop\\Projects\\demo\\src\\demo-e2e\\src\\test\\java\\com\\example\\e2e\\test\\testData\\";
    @Autowired
    private ProductControllerFeign productController;
    private ResponseEntity response;
    private ProductDTO productDTO;
    private CreateProductDTO createProductDTO;
    private ErrorResponse errorResponse;

    @Given("create product request DTO")
    public void setCreateProductDTO() throws IOException {
        Characteristics characteristics = new BookCharacteristics("Eliade", 1997, 300);
        createProductDTO = CreateProductDTO.builder()
                .name("Test Product")
                .numberOfProducts(1)
                .characteristics(characteristics)
                .description("Book Description Test")
                .build();
    }

    @When("post request for product")
    public void createProduct() throws JsonProcessingException {
        try {
            response = productController.createProduct(createProductDTO);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("created status and message returned for product")
    public void assertSuccessfulResponse() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully added product!", response.getBody());
    }

    @Given("empty create product dto")
    public void invalidCreateProductDTO() {
        createProductDTO = CreateProductDTO.builder()
                .name(" ")
                .description(" ")
                .build();
    }

    @Then("bad request status for product")
    public void assertErrorResponse() {
        assertNotNull(errorResponse);
        assertEquals("BAD_REQUEST", errorResponse.getStatus());
        assertEquals("Invalid field name", errorResponse.getMessage());
    }

    @Given("update product dto with valid data")
    public void validUpdateProductDTO() throws IOException {
        productDTO = jsonConverter.asObject(ProductDTO.class, DATA_FOLDER_PATH + "updateProductData.json");
    }

    @When("put request for product")
    public void makeUpdateRequest() throws JsonProcessingException {
        try {
            response = productController.updateProduct(productDTO, 6L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("accepted put request for product is returned")
    public void asserSuccessfulUpdate() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Successfully updated product!", response.getBody());
    }

    @Given("update product dto with invalid data")
    public void setInvalidProductDTO() {
        productDTO = ProductDTO.builder()
                .name("")
                .build();
    }

    @When("get product by id")
    public void getProductById() throws JsonProcessingException {
        try {
            response = productController.getProduct(6L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("the product with that id is returned")
    public void retrieveProduct() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        Product product = (Product) response.getBody();
        assertNotNull(product);
        assertEquals("Test Product", product.getName());
    }

    @When("get product by invalid id")
    public void getProductByInvalidId() {
        try {
            response = productController.getProduct(0L);
        } catch (Exception e) {
            response = new ResponseEntity<String>(HttpStatus.NOT_FOUND);
        }
    }

    @Then("not found status is returned for product")
    public void checkErrorResponse() {
        assertTrue(response.getStatusCode().isError());
    }

    @When("delete product for valid id")
    public void deleteExistentProduct() throws JsonProcessingException {
        try {
            response = productController.deleteProduct(6L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("product gets deleted")
    public void assertSuccessfulDeletion() {
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals("Product deleted successfully!", response.getBody());
    }

    @When("delete product for invalid id")
    public void deleteNonexistentProduct() throws JsonProcessingException {
        try {
            response = productController.deleteProduct(0L);
        } catch (FeignException e) {
            errorResponse = new ObjectMapper().readValue(e.contentUTF8(), ErrorResponse.class);
        }
    }

    @Then("not found product status is returned")
    public void assertNotFoundProductResponse() {
        assertNotNull(errorResponse);
        assertEquals("NOT_FOUND", errorResponse.getStatus());
    }
}
