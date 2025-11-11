package com.example.demo.seller.service;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import com.example.demo.seller.repository.SellerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SellerService implements SellerServiceMain{
    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;

    public void create(CreateSellerDTO sellerDTO) {
        validateInput(sellerDTO.getName(), sellerDTO.getEmail(), sellerDTO.getLocation());
        Seller seller = sellerMapper.createSellerFromDTO(sellerDTO);
        sellerRepository.save(seller);
    }

    private void validateInput(String name, String email, String location){
        if(Objects.nonNull(name) && (name.isEmpty() || name.trim().isEmpty()))
            throw new IllegalArgumentException("name");
        if (Objects.nonNull(email) && (email.isEmpty() || email.trim().isEmpty()))
            throw new IllegalArgumentException("email");
        if(Objects.nonNull(location) && (location.isEmpty() || location.trim().isEmpty()))
            throw new IllegalArgumentException("location");
    }

    public void update(SellerDTO sellerDTO, Long sellerId) {
        validateInput(sellerDTO.getName(), sellerDTO.getEmail(), sellerDTO.getLocation());
        Seller seller = findOne(sellerId);
        sellerMapper.updateSellerFromDTO(sellerDTO, seller);
        sellerRepository.save(seller);
    }

    public void delete(Long id) {
        Seller seller = findOne(id);
        sellerRepository.delete(seller);
    }


    public Seller findOne(Long id) {
        return sellerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Seller does not exist."));
    }
}
