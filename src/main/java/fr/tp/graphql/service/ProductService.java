package fr.tp.graphql.service;

import fr.tp.graphql.entity.Product;
import fr.tp.graphql.input.ProductInput;
import fr.tp.graphql.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository repository;
    private final CategoryService categoryService;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }

    public List<Product> findByCategory(Long categoryId) {
        categoryService.findById(categoryId);
        return repository.findByCategoryId(categoryId);
    }

    @Transactional
    public Product create(ProductInput input) {
        Product entity = new Product();
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public Product update(Long id, ProductInput input) {
        Product entity = findById(id);
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public boolean delete(Long id) {
        repository.delete(findById(id));
        return true;
    }

    private void apply(Product entity, ProductInput input) {
        InputChecks.requiredText(input.name(), "Le nom");
        InputChecks.optionalText(input.description(), "La description");
        if (input.price() == null || input.price().signum() < 0
                || input.price().compareTo(new java.math.BigDecimal("9999999999.99")) > 0
                || input.price().stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Le prix doit être positif ou nul, avec au plus 2 décimales (maximum 9999999999.99)");
        }
        if (input.stock() == null || input.stock() < 0) {
            throw new IllegalArgumentException("Le stock doit être positif ou nul");
        }
        entity.setCategory(categoryService.findById(input.categoryId()));
        entity.setName(input.name().trim());
        entity.setDescription(input.description());
        entity.setPrice(input.price());
        entity.setStock(input.stock());
    }
}
