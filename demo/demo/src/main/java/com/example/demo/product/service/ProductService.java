package com.example.demo.product.service;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
import com.example.demo.product.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductServiceMain {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public void create(CreateProductDTO productDTO) {
        validateInput(productDTO.getName(), productDTO.getDescription());
        checkNumberOfProductsInDTO(productDTO.getNumberOfProducts());
        Product product = productMapper.createProductFromDTO(productDTO);
        product.setDateCreated(LocalDate.now());
        productRepository.save(product);
    }

    private void validateInput(String name, String description){
        if(Objects.nonNull(name) && (name.isEmpty() || name.trim().isEmpty()))
            throw new IllegalArgumentException("name");
        if(Objects.nonNull(description) && (description.isEmpty() || description.trim().isEmpty()))
            throw new IllegalArgumentException("description");
    }

    private void checkNumberOfProductsInDTO(Integer numberOfProducts) {
        if (Objects.nonNull(numberOfProducts) && numberOfProducts < 0)
            throw new IllegalArgumentException();
    }

    public void update(ProductDTO productDTO, Long id) {
        validateInput(productDTO.getName(), productDTO.getDescription());
        Product product = findOne(id);
        checkNumberOfProductsInDTO(productDTO.getNumberOfProducts());
        productMapper.updateProductFromDTO(productDTO, product);
        productRepository.save(product);
    }

    public void delete(Long id) {
        Product product = findOne(id);
        productRepository.delete(product);
    }

    public Product findOne(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product doesn't exist."));
    }
}
