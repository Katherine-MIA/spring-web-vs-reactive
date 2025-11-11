package com.example.demo.controllerlayer;

import com.example.demo.category.controller.CategoryController;
import com.example.demo.category.service.CategoryServiceMain;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {
    private static final String URI = "/api/category";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private CategoryServiceMain service;

    @Test
    void getAllCategoriesForNoLanguageParam() throws Exception {
        mockMvc.perform(get(URI))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        verify(service, times(1)).getProductsByCategory(null);
    }

    @Test
    void getProductsForFrenchCategories() throws Exception {
        mockMvc.perform(get(URI + "?ln=fr"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        verify(service, times(1)).getProductsByCategory("fr");
    }
}
