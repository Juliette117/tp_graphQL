package fr.tp.graphql.service;

import fr.tp.graphql.entity.Review;
import fr.tp.graphql.input.ReviewInput;
import fr.tp.graphql.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {
    private final ReviewRepository repository;
    private final ProductService productService;

    public List<Review> findAll() {
        return repository.findAll();
    }

    public Review findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", id));
    }

    public List<Review> findByProduct(Long productId) {
        productService.findById(productId);
        return repository.findByProductId(productId);
    }

    @Transactional
    public Review create(ReviewInput input) {
        Review entity = new Review();
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public Review update(Long id, ReviewInput input) {
        Review entity = findById(id);
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public boolean delete(Long id) {
        repository.delete(findById(id));
        return true;
    }

    private void apply(Review entity, ReviewInput input) {
        InputChecks.requiredText(input.author(), "L'auteur");
        InputChecks.optionalText(input.comment(), "Le commentaire");
        if (input.rating() == null || input.rating() < 1 || input.rating() > 5) {
            throw new IllegalArgumentException("La note doit être comprise entre 1 et 5");
        }
        entity.setProduct(productService.findById(input.productId()));
        entity.setAuthor(input.author().trim());
        entity.setComment(input.comment());
        entity.setRating(input.rating());
    }
}
