package fr.tp.graphql.controller;

import fr.tp.graphql.entity.Review;
import fr.tp.graphql.input.ReviewInput;
import fr.tp.graphql.service.ReviewService;
import fr.tp.graphql.entity.Product;
import fr.tp.graphql.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    private final ProductService productService;

    @QueryMapping
    public List<Review> reviews() {
        return reviewService.findAll();
    }

    @QueryMapping
    public Review review(@Argument Long id) {
        return reviewService.findById(id);
    }

    @QueryMapping
    public List<Review> reviewsByProduct(@Argument Long productId) {
        return reviewService.findByProduct(productId);
    }

    @MutationMapping
    public Review createReview(@Argument ReviewInput input) {
        return reviewService.create(input);
    }

    @MutationMapping
    public Review updateReview(@Argument Long id, @Argument ReviewInput input) {
        return reviewService.update(id, input);
    }

    @MutationMapping
    public boolean deleteReview(@Argument Long id) {
        return reviewService.delete(id);
    }

    @SchemaMapping
    public Product product(Review review) {
        return productService.findById(review.getProduct().getId());
    }

    @SchemaMapping
    public String createdAt(Review review) {
        return review.getCreatedAt().toString();
    }
}
