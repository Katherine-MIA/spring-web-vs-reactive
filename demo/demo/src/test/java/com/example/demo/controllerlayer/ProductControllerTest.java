package com.example.demo.controllerlayer;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductController;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
import com.example.demo.product.service.ProductServiceMain;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    private static final String NAME = "Test Product";
    private static final String URI = "/product/";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private ProductServiceMain service;

    @Test
    void createValidProduct() throws Exception {
        CreateProductDTO productDTO = CreateProductDTO.builder()
                .name(NAME)
                .build();
        mockMvc.perform(MockMvcRequestBuilders.post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(productDTO)))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void updateProductName() throws Exception {
        ProductDTO productDTO = ProductDTO.builder()
                .name(NAME)
                .build();
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(productDTO)))
                .andExpect(status().isAccepted());
    }

    @Test
    void updateProductNullRequestBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void deleteProduct() throws Exception {
        mockMvc.perform(delete(URI + "{id}", 1))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(service, times(1)).delete(1L);
    }

    @Test
    void getProductForExistingId() throws Exception {
        Product product = new Product();
        product.setName(NAME);
        when(service.findOne(anyLong())).thenReturn(product);
        mockMvc.perform(get(URI + "{id}", 1))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(NAME));
    }

    @Test
    void getNonExistingProduct() throws Exception {
        String errorMessage = "Product doesn't exist.";
        when(service.findOne(anyLong())).thenThrow(new EntityNotFoundException(errorMessage));
        mockMvc.perform(get(URI+"{id}", 0))
                .andDo(print())
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value(errorMessage));
    }
}
