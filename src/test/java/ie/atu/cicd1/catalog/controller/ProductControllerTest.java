package ie.atu.cicd1.catalog.controller;

import ie.atu.cicd1.catalog.model.Product;
import ie.atu.cicd1.catalog.service.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ie.atu.cicd1.catalog.model.Category;

import ie.atu.cicd1.catalog.dto.CreateProductRequest;
import org.springframework.http.MediaType;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProductsAsJson() throws Exception {

        BigDecimal price = new BigDecimal("100");

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));

        when(productService.getByMinPrice(price))
                .thenReturn(List.of(laptop));

        mockMvc.perform(get("/products/min-price")
                        .param("price", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"));

        verify(productService).getByMinPrice(price);
    }

    @Test
    void missingPriceReturnsBadRequest() throws Exception {

        mockMvc.perform(get("/products/min-price"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productService);
    }

    @Test
    void returnsProductsByCategory() throws Exception {

        Category category = new Category(1L, "Computers");

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        laptop.setCategory(category);

        when(productService.getByCategoryName("Computers"))
                .thenReturn(List.of(laptop));

        mockMvc.perform(get("/products/by-category")
                        .param("name", "Computers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].category.name").value("Computers"));

        verify(productService).getByCategoryName("Computers");
    }

    @Test
    void createsProductReturnsCreated() throws Exception {

        Category category = new Category(2L, "Accessories");

        CreateProductRequest request = new CreateProductRequest(
                "Keyboard",
                new BigDecimal("79.99"),
                2L
        );

        Product keyboard = new Product();
        keyboard.setName("Keyboard");
        keyboard.setPrice(new BigDecimal("79.99"));
        keyboard.setCategory(category);

        when(productService.createProduct(request))
                .thenReturn(keyboard);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Keyboard",
                                "price": 79.99,
                                "categoryId": 2
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Keyboard"))
                .andExpect(jsonPath("$.category.name").value("Accessories"));

        verify(productService).createProduct(request);
    }
}