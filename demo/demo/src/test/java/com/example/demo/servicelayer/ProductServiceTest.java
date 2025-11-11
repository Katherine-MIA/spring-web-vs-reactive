package com.example.demo.servicelayer;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
import com.example.demo.product.model.characteristics.BookCharacteristics;
import com.example.demo.product.model.characteristics.ClothingItemCharacteristics;
import com.example.demo.product.model.characteristics.PhoneCharacteristics;
import com.example.demo.product.repository.ProductRepository;
import com.example.demo.product.service.ProductMapper;
import com.example.demo.product.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doCallRealMethod;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @InjectMocks
    ProductService productService;
    @Mock
    ProductRepository productRepository;
    @Spy
    ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);
    @Captor
    private ArgumentCaptor<Product> productCaptor;

    @BeforeEach
    void setup() {

    }

    @Test
    void createValidProduct() {
        CreateProductDTO productDTO = CreateProductDTO.builder()
                .name("Product1").build();
        doCallRealMethod().when(productMapper).createProductFromDTO(productDTO);
        productService.create(productDTO);
        verify(productRepository).save(productCaptor.capture());
        Product product = productCaptor.getValue();
        assertEquals(productDTO.getName(), product.getName());
        assertNotNull(product.getDateCreated());
    }

    @Test
    void createFullValidProduct() {
        CreateProductDTO productDTO = CreateProductDTO.builder()
                .name("Product1")
                .numberOfProducts(11)
                .description("Something.")
                .characteristics(new PhoneCharacteristics("black", "Nokia", "3300", "1.5 GB")).build();
        doCallRealMethod().when(productMapper).createProductFromDTO(productDTO);
        productService.create(productDTO);
        verify(productRepository).save(productCaptor.capture());
        Product product = productCaptor.getValue();
        assertEquals(productDTO.getName(), product.getName());
        assertEquals(productDTO.getDescription(), product.getDescription());
        assertEquals(productDTO.getCharacteristics(), product.getCharacteristics());
        assertEquals(productDTO.getNumberOfProducts(), product.getNumberOfProducts());
        assertNotNull(product.getDateCreated());
    }

    @Test
    void createInvalidProduct() {
        CreateProductDTO createProductDTO = CreateProductDTO.builder()
                .name("ProductP")
                .numberOfProducts(-1)
                .build();
        assertThrows(IllegalArgumentException.class, () -> productService.create(createProductDTO));
    }

    @Test
    void createProductWithBookCharacteristics() {
        CreateProductDTO createProductDTO = CreateProductDTO.builder()
                .name("Book")
                .characteristics(new BookCharacteristics("Author", 1997, 333))
                .build();
        productService.create(createProductDTO);
        verify(productRepository).save(productCaptor.capture());
        Product product = productCaptor.getValue();
        assertEquals(createProductDTO.getName(), product.getName());
        assertTrue(createProductDTO.getCharacteristics() instanceof BookCharacteristics);
        assertEquals(createProductDTO.getCharacteristics(), product.getCharacteristics());
    }

    @Test
    void updateWithValidNumberOfProducts() {
        Product product = new Product();
        product.setName("Product");
        ProductDTO productDTO = ProductDTO.builder()
                .numberOfProducts(1).build();
        Optional<Product> optionalProduct = Optional.of(product);
        when(productRepository.findById(nullable(Long.class))).thenReturn(optionalProduct);
        doCallRealMethod().when(productMapper).updateProductFromDTO(productDTO, product);
        productService.update(productDTO, 1L);
        verify(productRepository).save(productCaptor.capture());
        Product productResult = productCaptor.getValue();
        assertEquals(productDTO.getNumberOfProducts(), productResult.getNumberOfProducts());
    }

    @Test
    void updateProductOnEveryField() {
        Product product = new Product();
        product.setName("Product");
        ProductDTO productDTO = ProductDTO.builder()
                .numberOfProducts(11)
                .name("New Product")
                .description("Description.")
                .characteristics(new ClothingItemCharacteristics("Purple", "Mike", "M"))
                .build();
        Optional<Product> optionalProduct = Optional.of(product);
        when(productRepository.findById(nullable(Long.class))).thenReturn(optionalProduct);
        doCallRealMethod().when(productMapper).updateProductFromDTO(productDTO, product);
        productService.update(productDTO, 1L);
        verify(productRepository).save(productCaptor.capture());
        Product productResult = productCaptor.getValue();
        assertEquals(productDTO.getNumberOfProducts(), productResult.getNumberOfProducts());
        assertEquals(productDTO.getName(), productResult.getName());
        assertEquals(productDTO.getCharacteristics(), productResult.getCharacteristics());
        assertEquals(productDTO.getDescription(), productResult.getDescription());
    }

    @Test
    void updateWithInvalidNumberOfProducts() {
        Product product = new Product();
        product.setName("Product");
        ProductDTO productDTO = ProductDTO.builder()
                .numberOfProducts(-11).build();
        Optional<Product> optionalProduct = Optional.of(product);
        when(productRepository.findById(nullable(Long.class))).thenReturn(optionalProduct);
        assertThrows(IllegalArgumentException.class, () -> productService.update(productDTO, 1L));
        verify(productRepository, never()).save(product);
    }

    @Test
    void deleteNonexistentProduct() {
        assertThrows(EntityNotFoundException.class, () -> productService.delete(null));
        verify(productRepository, never()).delete(null);
    }

    @Test
    void findProductByNullId() {
        assertThrows(EntityNotFoundException.class, () -> productService.findOne(null));
    }

}
