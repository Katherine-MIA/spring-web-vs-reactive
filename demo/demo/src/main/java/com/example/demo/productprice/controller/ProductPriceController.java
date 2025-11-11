package com.example.demo.productprice.controller;

import com.example.demo.productprice.model.ProductPrice;
import com.example.demo.productprice.service.ProductPriceServiceMain;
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
@RequestMapping("product-price")
@RequiredArgsConstructor
public class ProductPriceController {
    private final ProductPriceServiceMain productPriceService;

    @Operation(summary = "Create a product price")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Created product price",
                    content = @Content),
            @ApiResponse(
                    responseCode = "400",
                    description = "Product price cannot be null",
                    content = @Content
            ),
            @ApiResponse(responseCode = "500",
                    description = "Could not save product price",
                    content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<String> createProductPrice(@Valid @RequestBody CreateProductPriceDTO productPriceDTO) {
        productPriceService.create(productPriceDTO);
        return new ResponseEntity<>("Successfully added product price.", HttpStatus.CREATED);
    }

    @Operation(summary = "Update product price by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Updated product price",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Product price not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not update product price",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProductPrice(@RequestBody ProductPriceDTO productPriceDTO, @PathVariable Long id) {
        productPriceService.update(productPriceDTO, id);
        return new ResponseEntity<>("Successfully updated product price.", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Delete product price by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Deleted the product price"),
            @ApiResponse(responseCode = "404",
                    description = "Product price not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not delete product price",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductPrice(@PathVariable Long id) {
        productPriceService.delete(id);
        return new ResponseEntity<>("Successfully deleted product price.", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get product price by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found product price",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductPrice.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Product price not found.",
                    content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<ProductPrice> getProductPrice(@PathVariable Long id){
        ProductPrice productPrice = productPriceService.findOne(id);
        return new ResponseEntity<>(productPrice, HttpStatus.OK);
    }

}
