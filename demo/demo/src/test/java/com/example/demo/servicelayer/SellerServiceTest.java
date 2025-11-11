package com.example.demo.servicelayer;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import com.example.demo.seller.repository.SellerRepository;
import com.example.demo.seller.service.SellerMapper;
import com.example.demo.seller.service.SellerService;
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
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doCallRealMethod;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SellerServiceTest {
    @InjectMocks
    private SellerService sellerService;
    @Mock
    private SellerRepository sellerRepository;
    @Spy
    private SellerMapper sellerMapper = Mappers.getMapper(SellerMapper.class);
    @Captor
    private ArgumentCaptor<Seller> sellerCaptor;

    @BeforeEach
    void setup() {
    }

    @Test
    void createSeller() {
        CreateSellerDTO sellerDTO = CreateSellerDTO.builder()
                .name("Seller")
                .email("seller@mail.com")
                .location("Paris").build();
        doCallRealMethod().when(sellerMapper).createSellerFromDTO(sellerDTO);
        sellerService.create(sellerDTO);
        verify(sellerRepository).save(sellerCaptor.capture());
        Seller seller = sellerCaptor.getValue();
        assertEquals(sellerDTO.getName(), seller.getName());
        assertEquals(sellerDTO.getEmail(), seller.getEmail());
        assertEquals(sellerDTO.getLocation(), seller.getLocation());
    }

    @Test
    void updateSeller() {
        SellerDTO sellerDTO = SellerDTO.builder()
                .email("wtvr@mail.com").build();
        Seller seller = new Seller();
        seller.setName("Top Seller");
        seller.setEmail("mail@mail.com");
        Optional<Seller> optionalSeller = Optional.of(seller);
        doCallRealMethod().when(sellerMapper).updateSellerFromDTO(sellerDTO, seller);
        doReturn(optionalSeller).when(sellerRepository).findById(anyLong());
        sellerService.update(sellerDTO, 1L);
        verify(sellerRepository).save(sellerCaptor.capture());
        Seller sellerResult = sellerCaptor.getValue();
        assertEquals(sellerDTO.getEmail(), sellerResult.getEmail());
        assertEquals(seller.getName(), sellerResult.getName());
    }

    @Test
    void deleteNonexitentSeller() {
        assertThrows(EntityNotFoundException.class, () -> sellerService.findOne(null));
        verify(sellerRepository, never()).delete(null);
    }

    @Test
    void findByNullId() {
        assertThrows(EntityNotFoundException.class, () -> sellerService.findOne(null));
    }
}
