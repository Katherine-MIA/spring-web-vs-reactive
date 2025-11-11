package com.example.demo.category.controller;

import com.example.demo.category.service.CategoryServiceMain;
import com.example.demo.product.model.Product;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SuppressWarnings("unused")
@RestController
@RequiredArgsConstructor
@RequestMapping("api")
public class CategoryController {
    private final CategoryServiceMain categoryService;

    @Operation(summary = "Get products by category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found products",
                    content = { @Content(mediaType = "application/json",
                            array = @ArraySchema( schema = @Schema(implementation = Product.class)))}),
            @ApiResponse(responseCode = "404",
                    description = "Products not found.",
                    content = @Content)})
    @GetMapping("/category")
    public List<Product> getProductsByCategory(@RequestParam(name = "ln", required = false) String language) {
        return categoryService.getProductsByCategory(language);
    }
}
