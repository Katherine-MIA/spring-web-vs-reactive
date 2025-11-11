package com.example.demo.seller.controller;

import com.example.demo.seller.model.Seller;
import com.example.demo.seller.service.SellerServiceMain;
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
@RequestMapping("seller")
@RequiredArgsConstructor
public class SellerController {
    private final SellerServiceMain service;

    @Operation(summary = "Create a seller")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Created seller",
                    content = @Content),
            @ApiResponse(
                    responseCode = "400",
                    description = "Seller cannot be null",
                    content = @Content
            ),
            @ApiResponse(responseCode = "500",
                    description = "Could not save seller",
                    content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<String> createSeller(@Valid @RequestBody CreateSellerDTO sellerDTO) {
        service.create(sellerDTO);
        return new ResponseEntity<>("Successfully added seller.", HttpStatus.CREATED);
    }

    @Operation(summary = "Update seller by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Updated seller",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Seller not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not update seller",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<String> updateSeller(@RequestBody SellerDTO sellerDTO, @PathVariable Long id) {
        service.update(sellerDTO, id);
        return new ResponseEntity<>("Successfully updated seller.", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Delete seller by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202",
                    description = "Deleted the seller"),
            @ApiResponse(responseCode = "404",
                    description = "Seller not found",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Could not delete comment",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSeller(@PathVariable Long id) {
        service.delete(id);
        return new ResponseEntity<>("Successfully deleted seller.", HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get seller by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Found seller",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = Seller.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Seller not found.",
                    content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSeller(@PathVariable Long id) {
        Seller seller = service.findOne(id);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }
}
