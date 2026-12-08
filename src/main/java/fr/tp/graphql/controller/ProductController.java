package fr.tp.graphql.controller;

import fr.tp.graphql.entity.Product;
import fr.tp.graphql.input.ProductInput;
import fr.tp.graphql.service.ProductService;
import fr.tp.graphql.entity.Category;
import fr.tp.graphql.entity.Review;
import fr.tp.graphql.service.CategoryService;
import fr.tp.graphql.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final CategoryService categoryService;
    private final ReviewService reviewService;

    @QueryMapping
    public List<Product> products() {
        return productService.findAll();
    }

    @QueryMapping
    public Product product(@Argument Long id) {
        return productService.findById(id);
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId) {
        return productService.findByCategory(categoryId);
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        return productService.create(input);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument ProductInput input) {
        return productService.update(id, input);
    }

    @MutationMapping
    public boolean deleteProduct(@Argument Long id) {
        return productService.delete(id);
    }

    @SchemaMapping
    public Category category(Product product) {
        return categoryService.findById(product.getCategory().getId());
    }

    @SchemaMapping
    public List<Review> reviews(Product product) {
        return reviewService.findByProduct(product.getId());
    }
}
