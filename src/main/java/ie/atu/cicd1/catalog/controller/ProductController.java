package ie.atu.cicd1.catalog.controller;

import ie.atu.cicd1.catalog.model.Product;
import ie.atu.cicd1.catalog.service.ProductService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.List;

import ie.atu.cicd1.catalog.dto.CreateProductRequest;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @GetMapping("/min_price")
    public List<Product> getByMinPrice(@RequestParam BigDecimal minPrice) {
        return productService.getByMinPrice(minPrice);
    }

    @GetMapping("/min-price")
    public List<Product> getProductsByMinPrice(
            @RequestParam("price") BigDecimal price) {
        return productService.getByMinPrice(price);
    }

    @GetMapping("/by-category")
    public List<Product> getByCategoryName(
            @RequestParam("name") String name) {
        return productService.getByCategoryName(name);
    }
}
