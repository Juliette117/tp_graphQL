package fr.tp.graphql.service;

import fr.tp.graphql.entity.Category;
import fr.tp.graphql.input.CategoryInput;
import fr.tp.graphql.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository repository;

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));
    }

    @Transactional
    public Category create(CategoryInput input) {
        Category entity = new Category();
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public Category update(Long id, CategoryInput input) {
        Category entity = findById(id);
        apply(entity, input);
        return repository.save(entity);
    }

    @Transactional
    public boolean delete(Long id) {
        repository.delete(findById(id));
        return true;
    }

    private void apply(Category entity, CategoryInput input) {
        InputChecks.requiredText(input.name(), "Le nom");
        InputChecks.optionalText(input.description(), "La description");
        entity.setName(input.name().trim());
        entity.setDescription(input.description());
    }
}
