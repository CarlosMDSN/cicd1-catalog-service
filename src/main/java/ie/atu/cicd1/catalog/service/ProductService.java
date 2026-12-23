package ie.atu.cicd1.catalog.service;

import ie.atu.cicd1.catalog.model.Category;
import ie.atu.cicd1.catalog.model.Product;
import ie.atu.cicd1.catalog.repository.CategoryRepository;
import ie.atu.cicd1.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ie.atu.cicd1.catalog.dto.CreateProductRequest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
   private final ProductRepository productRepository;
   private final CategoryRepository categoryRepository;

   public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
       this.productRepository = productRepository;
       this.categoryRepository = categoryRepository;
   }
public List<Product> getAllProducts() {
       return productRepository.findAll();
}
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Product create(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));
    }
    public List<Product> getByMinPrice(BigDecimal minPrice) {
        return productRepository.findByMinPrice(minPrice);
    }

    public Product createProduct(CreateProductRequest request) {

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Category not found"
                ));

        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setCategory(category);

        return productRepository.save(product);
    }

    public List<Product> getByCategoryName(String name) {
        return productRepository.findByCategoryName(name);
    }
}

