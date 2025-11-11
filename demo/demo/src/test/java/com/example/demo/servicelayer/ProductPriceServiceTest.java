package com.example.demo.servicelayer;

import com.example.demo.product.model.Product;
import com.example.demo.product.model.characteristics.BookCharacteristics;
import com.example.demo.product.service.ProductServiceMain;
import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
import com.example.demo.productprice.repository.ProductPriceRepository;
import com.example.demo.productprice.service.ProductPriceService;
import com.example.demo.seller.model.Seller;
import com.example.demo.seller.service.SellerServiceMain;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductPriceServiceTest {
    private Seller seller;
    private Product product;
    @InjectMocks
    private ProductPriceService productPriceService;
    @Mock
    private ProductPriceRepository productPriceRepository;
    @Mock
    private ProductServiceMain productService;
    @Mock
    private SellerServiceMain sellerService;
    @Captor
    private ArgumentCaptor<ProductPrice> productPriceCaptor;

    @BeforeEach
    void setup() {
        seller = new Seller();
        seller.setName("Default");
        seller.setEmail("default@mail.com");
        seller.setLocation("Default");
        when(sellerService.findOne(anyLong())).thenReturn(seller);
        product = new Product();
        product.setName("Default");
        product.setNumberOfProducts(0);
        product.setDescription("Default");
        product.setCharacteristics(new BookCharacteristics("A", 1999, 300));
        when(productService.findOne(anyLong())).thenReturn(product);
    }

    @Test
    void createValidProductPrice() {
        CreateProductPriceDTO productPriceDTO = CreateProductPriceDTO.builder()
                .price(100.00)
                .productId(1L)
                .sellerId(1L)
                .build();
        productPriceService.create(productPriceDTO);
        verify(productPriceRepository).save(productPriceCaptor.capture());
        ProductPrice productPrice = productPriceCaptor.getValue();
        assertEquals(productPrice.getProduct(), product);
        assertEquals(productPrice.getPrice(), productPriceDTO.getPrice());
        assertEquals(productPrice.getSeller(), seller);
    }

    @Test
    void updateReferences() {
        ProductPriceDTO productPriceDTO = ProductPriceDTO.builder()
                .sellerId(1L)
                .productId(1L)
                .build();
        ProductPrice productPrice = new ProductPrice();
        when(productPriceRepository.findById(anyLong())).thenReturn(Optional.of(productPrice));
        productPriceService.update(productPriceDTO, 1L);
        verify(productPriceRepository).save(productPriceCaptor.capture());
        ProductPrice result = productPriceCaptor.getValue();
        assertEquals(product, result.getProduct());
        assertEquals(seller, result.getSeller());
    }
}
