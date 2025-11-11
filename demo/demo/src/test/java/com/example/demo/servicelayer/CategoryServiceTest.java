package com.example.demo.servicelayer;

import com.example.demo.category.model.Category;
import com.example.demo.category.repository.CategoryRepository;
import com.example.demo.category.service.CategoryService;
import com.example.demo.product.model.Product;
import com.example.demo.product.model.characteristics.BookCharacteristics;
import com.example.demo.product.model.characteristics.ClothingItemCharacteristics;
import com.example.demo.product.model.characteristics.PhoneCharacteristics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    @InjectMocks
    CategoryService categoryService;
    @Mock
    private CategoryRepository categoryRepository;
    private List<Category> categories;

    @BeforeEach
    void setup() {
        Product product1 = new Product();
        product1.setName("P1");
        product1.setCharacteristics(new BookCharacteristics("A1", 1999, 300));
        Product product2 = new Product();
        product2.setName("P2");
        product2.setCharacteristics(new ClothingItemCharacteristics("C1", "N", "M"));
        Product product3 = new Product();
        product3.setName("P3");
        product3.setCharacteristics(new PhoneCharacteristics("C3", "Ex", "S+", "8GB"));
        Category c1 = new Category();
        c1.setProduct(product3);
        c1.setType("c1");
        Category c2 = new Category();
        c2.setType("c2");
        c2.setProduct(product2);
        Category c3 = new Category();
        c3.setType("c3");
        c3.setProduct(product1);
        categories = List.of(c1, c2, c3);
    }

    @Test
    void getProductsByExistingLanguageFr() {
        when(categoryRepository.findByType("c2")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c2"))
                .toList());
        when(categoryRepository.findByType("c3")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c3"))
                .toList());
        List<Product> resultCategories = categoryService.getProductsByCategory("fr");
        Optional<Product> resultCat1 = resultCategories.stream().filter(e -> e.getName().equals("P3")).findFirst();
        assertTrue(resultCat1.isEmpty());
    }

    @Test
    void getProductsByExistingLanguageRo() {
        when(categoryRepository.findByType("c1")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c1"))
                .toList());
        when(categoryRepository.findByType("c2")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c2"))
                .toList());
        List<Product> resultCategories = categoryService.getProductsByCategory("ro");
        Optional<Product> resultCat3 = resultCategories.stream().filter(e -> e.getName().equals("P1")).findFirst();
        assertTrue(resultCat3.isEmpty());
    }

    @Test
    void getProductsByNonexistentLanguage() {
        when(categoryRepository.findByType("c1")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c1"))
                .toList());
        when(categoryRepository.findByType("c2")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c2"))
                .toList());
        when(categoryRepository.findByType("c3")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c3"))
                .toList());
        List<Product> resultCategories = categoryService.getProductsByCategory("de");
        Optional<Product> resultCat1 = resultCategories.stream()
                .filter(e -> e.getName().equals("P3"))
                .findFirst();
        Optional<Product> resultCat2 = resultCategories.stream()
                .filter(e -> e.getName().equals("P2"))
                .findFirst();
        Optional<Product> resultCat3 = resultCategories.stream()
                .filter(e -> e.getName().equals("P1"))
                .findFirst();
        assertTrue(resultCat1.isPresent());
        assertTrue(resultCat1.get().getCharacteristics() instanceof PhoneCharacteristics);
        assertTrue(resultCat2.isPresent());
        assertTrue(resultCat2.get().getCharacteristics() instanceof ClothingItemCharacteristics);
        assertTrue(resultCat3.isPresent());
        assertTrue(resultCat3.get().getCharacteristics() instanceof BookCharacteristics);
    }

    @Test
    void getProductsByNullLanguage() {
        when(categoryRepository.findByType("c1")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c1"))
                .toList());
        when(categoryRepository.findByType("c2")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c2"))
                .toList());
        when(categoryRepository.findByType("c3")).thenReturn(categories.stream()
                .filter(c -> c.getType().equals("c3"))
                .toList());
        List<Product> resultCategories = categoryService.getProductsByCategory(null);
        Optional<Product> resultCat1 = resultCategories.stream()
                .filter(e -> e.getName().equals("P3"))
                .findFirst();
        Optional<Product> resultCat2 = resultCategories.stream()
                .filter(e -> e.getName().equals("P2"))
                .findFirst();
        Optional<Product> resultCat3 = resultCategories.stream()
                .filter(e -> e.getName().equals("P1"))
                .findFirst();
        assertTrue(resultCat1.isPresent());
        assertTrue(resultCat1.get().getCharacteristics() instanceof PhoneCharacteristics);
        assertTrue(resultCat2.isPresent());
        assertTrue(resultCat2.get().getCharacteristics() instanceof ClothingItemCharacteristics);
        assertTrue(resultCat3.isPresent());
        assertTrue(resultCat3.get().getCharacteristics() instanceof BookCharacteristics);
    }
}
