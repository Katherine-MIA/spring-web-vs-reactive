package com.example.demo.product.controller;

import com.example.demo.product.model.Product;
import com.example.demo.product.service.ProductServiceMain;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SuppressWarnings("unused")
@RestController
@RequestMapping("product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServiceMain productService;

    @Operation(summary = "Create a product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Created product",
                    content = @Content),
            @ApiResponse(
                    responseCode = "400",
                    description = "Product cannot be null",
                    content = @Content
            ),
            @ApiResponse(responseCode = "500",
                    description = "Could not save product",
                    content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<String> createProduct(@Valid @RequestBody CreateProductDTO productDTO) {
        productService.create(productDTO);
        return new ResponseEntity<>("Successfully added product!", HttpStatus.CREATED);
    }

    @Operation(summary = "Update product by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Updated product",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Product not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not update product",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@RequestBody ProductDTO productDTO, @PathVariable Long id) {
        productService.update(productDTO, id);
        return new ResponseEntity<>("Successfully updated product!", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Delete product by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Deleted the product"),
            @ApiResponse(responseCode = "404",
                    description = "Seller not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not delete product",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return new ResponseEntity<>("Product deleted successfully!", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get product by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found product",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = Product.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Product not found.",
                    content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = productService.findOne(id);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }
}
