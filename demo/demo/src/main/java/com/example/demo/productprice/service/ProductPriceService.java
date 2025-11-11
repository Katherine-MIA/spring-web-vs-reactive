package com.example.demo.productprice.service;

import com.example.demo.product.service.ProductServiceMain;
import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
import com.example.demo.productprice.repository.ProductPriceRepository;
import com.example.demo.seller.service.SellerServiceMain;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductPriceService implements ProductPriceServiceMain {
    private final ProductPriceRepository productPriceRepository;
    private final ProductServiceMain productService;
    private final SellerServiceMain sellerService;

    public void create(CreateProductPriceDTO productPriceDTO) {
        checkPrice(productPriceDTO.getPrice());
        ProductPrice productPrice = new ProductPrice();
        productPrice.setProduct(productService.findOne(productPriceDTO.getProductId()));
        productPrice.setSeller(sellerService.findOne(productPriceDTO.getSellerId()));
        productPrice.setPrice(productPriceDTO.getPrice());
        productPriceRepository.save(productPrice);
    }

    private void checkPrice(Double price) {
        if (price <= 0) throw new IllegalArgumentException("price");
    }

    public void update(ProductPriceDTO productPriceDTO, Long id) {
        ProductPrice productPrice = findOne(id);
        if (Objects.nonNull(productPriceDTO.getPrice())) {
            checkPrice(productPriceDTO.getPrice());
            productPrice.setPrice(productPriceDTO.getPrice());
        }
        updateReferences(productPriceDTO.getProductId(), productPriceDTO.getSellerId(), productPrice);
        productPriceRepository.save(productPrice);
    }

    private void updateReferences(Long productId, Long sellerId, ProductPrice productPrice) {
        if (Objects.nonNull(productId))
            productPrice.setProduct(productService.findOne(productId));
        if (Objects.nonNull(sellerId))
            productPrice.setSeller(sellerService.findOne(sellerId));
    }

    public void delete(Long id) {
        ProductPrice productPrice = findOne(id);
        productPriceRepository.delete(productPrice);
    }

    public ProductPrice findOne(Long id) {
        return productPriceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product price does not exist."));
    }
}
