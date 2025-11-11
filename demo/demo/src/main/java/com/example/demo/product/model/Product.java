package com.example.demo.product.model;

import com.example.demo.category.model.Category;
import com.example.demo.comment.model.Comment;
import com.example.demo.product.model.characteristics.Characteristics;
import com.example.demo.productprice.model.ProductPrice;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.hypersistence.utils.hibernate.type.json.JsonType;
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
import org.hibernate.annotations.Type;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "product")
@Setter
@Getter
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Product.class)
public class  Product {
    @OneToMany(mappedBy = "product", orphanRemoval = true)
    @Setter(AccessLevel.NONE)
    private final List<Comment> productComments = new ArrayList<>();
    @OneToMany(mappedBy = "product", orphanRemoval = true)
    @Setter(AccessLevel.NONE)
    private final List<Category> categories = new ArrayList<>();
    @OneToMany(mappedBy = "product", orphanRemoval = true)
    @Setter(AccessLevel.NONE)
    private final List<ProductPrice> productPrices = new ArrayList<>();
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    @Setter(AccessLevel.NONE)
    private Long id;
    @NonNull
    private String name;
    private String description;
    @Column(name = "number_of_products")
    private Integer numberOfProducts;
    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private Characteristics characteristics;
    @NonNull
    @Column(name = "date_created")
    private LocalDate dateCreated;
}
