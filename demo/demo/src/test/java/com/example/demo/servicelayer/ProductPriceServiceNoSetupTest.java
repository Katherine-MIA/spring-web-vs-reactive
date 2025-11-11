package com.example.demo.servicelayer;

import com.example.demo.product.service.ProductServiceMain;
import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
import com.example.demo.productprice.repository.ProductPriceRepository;
import com.example.demo.productprice.service.ProductPriceService;
import com.example.demo.seller.service.SellerServiceMain;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductPriceServiceNoSetupTest {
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

    @Test
    void createInvalidProductPrice() {
        CreateProductPriceDTO productPriceDTO = CreateProductPriceDTO.builder()
                .price(-100.00)
                .productId(1L)
                .sellerId(1L)
                .build();
        assertThrows(IllegalArgumentException.class, () -> productPriceService.create(productPriceDTO));
    }

    @Test
    void updatePriceOnly() {
        ProductPriceDTO productPriceDTO = ProductPriceDTO.builder()
                .price(100.00)
                .build();
        ProductPrice productPrice = new ProductPrice();
        when(productPriceRepository.findById(anyLong())).thenReturn(Optional.of(productPrice));
        productPriceService.update(productPriceDTO, 1L);
        verify(productPriceRepository).save(productPriceCaptor.capture());
        ProductPrice result = productPriceCaptor.getValue();
        assertEquals(productPriceDTO.getPrice(), result.getPrice());
    }

    @Test
    void updateWrongPrice() {
        ProductPriceDTO productPriceDTO = ProductPriceDTO.builder()
                .price(-100.00)
                .build();
        ProductPrice productPrice = new ProductPrice();
        when(productPriceRepository.findById(anyLong())).thenReturn(Optional.of(productPrice));
        assertThrows(IllegalArgumentException.class, () -> productPriceService.update(productPriceDTO, 1L));
        verify(productPriceRepository, never()).save(any());
    }

    @Test
    void deleteNonexistentProductPrice() {
        assertThrows(EntityNotFoundException.class, () -> productPriceService.delete(null));
        verify(productPriceRepository, never()).delete(null);
    }

    @Test
    void findNonexistentProductPrice() {
        assertThrows(EntityNotFoundException.class, () -> productPriceService.findOne(null));
    }
}
