package com.example.demo.category.service;

import com.example.demo.category.model.Category;
import com.example.demo.category.repository.CategoryRepository;
import com.example.demo.product.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

@Service
@RequiredArgsConstructor
public class CategoryService implements CategoryServiceMain {
    private static final String CATEGORY = "category";
    private final CategoryRepository categoryRepository;

    public List<Product> getProductsByCategory(String language) {
        if (Objects.isNull(language))
            return getProductsForCategories(ResourceBundle.getBundle(CATEGORY));
        ResourceBundle resourceBundle = ResourceBundle.getBundle(CATEGORY, new Locale(language));
        return getProductsForCategories(resourceBundle);
    }

    private List<Product> getProductsForCategories(ResourceBundle resourceBundle) {
        List<Category> availableCategories = new ArrayList<>();
        resourceBundle.getKeys()
                .asIterator()
                .forEachRemaining(e -> availableCategories.addAll(categoryRepository.findByType(e)));
        return availableCategories.stream()
                .map(Category::getProduct)
                .toList();
    }
}
