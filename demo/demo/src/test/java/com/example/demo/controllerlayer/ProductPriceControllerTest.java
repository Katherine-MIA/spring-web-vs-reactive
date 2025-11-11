package com.example.demo.controllerlayer;

import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceController;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
import com.example.demo.productprice.service.ProductPriceService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductPriceController.class)
class ProductPriceControllerTest {
    private static final Double PRICE = 6000.00;
    private static final Long SELLER_ID = 1L;
    private static final Long PRODUCT_ID = 1L;
    private static final String URI = "/product-price/";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private ProductPriceService service;

    @Test
    void createProductPrice() throws Exception {
        CreateProductPriceDTO productPriceDTO = CreateProductPriceDTO.builder()
                .sellerId(SELLER_ID)
                .productId(PRODUCT_ID)
                .price(PRICE)
                .build();
        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(productPriceDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void updateProductPrice() throws Exception {
        ProductPriceDTO productPriceDTO = ProductPriceDTO.builder()
                .productId(PRODUCT_ID)
                .sellerId(SELLER_ID)
                .price(PRICE)
                .build();
        mockMvc.perform(put(URI + "{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(productPriceDTO)))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(service, times(1)).update(any(ProductPriceDTO.class), eq(1L));
    }

    @Test
    void updateNullRequestBody() throws Exception {
        mockMvc.perform(put(URI + "{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void deleteProductPrice() throws Exception {
        mockMvc.perform(delete(URI + "{id}", 1L))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(service, times(1)).delete(1L);
    }

    @Test
    void getProductPriceForExistingId() throws Exception {
        ProductPrice productPrice = new ProductPrice();
        productPrice.setPrice(PRICE);
        when(service.findOne(anyLong())).thenReturn(productPrice);
        this.mockMvc.perform(get(URI + "{id}", 1L))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(PRICE));
    }

    @Test
    void getProductPriceForNullId() throws Exception {
        String errorMessage = "Product price doesn't exist.";
        when(service.findOne(anyLong())).thenThrow(new EntityNotFoundException(errorMessage));
        this.mockMvc.perform(get(URI + "0"))
                .andDo(print())
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value(errorMessage));
    }
}
