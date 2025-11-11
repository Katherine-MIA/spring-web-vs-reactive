package com.example.demo.seller.model;

import com.example.demo.productprice.model.ProductPrice;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "seller")
@Setter
@Getter
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Seller.class)
public class Seller {
    @OneToMany(mappedBy = "seller", orphanRemoval = true)
    @Setter(AccessLevel.NONE)
    private final List<ProductPrice> productPrices = new ArrayList<>();
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seller_id")
    @Setter(AccessLevel.NONE)
    private Long id;
    @NonNull
    private String name;
    @NonNull
    private String location;
    @NonNull
    private String email;
}
