package com.marx.ecommerce.category.service;

import com.marx.ecommerce.category.dto.CategoryResponse;
import com.marx.ecommerce.category.dto.CreateCategoryRequest;
import com.marx.ecommerce.category.dto.UpdateCategoryRequest;
import com.marx.ecommerce.category.mapper.CategoryMapper;
import com.marx.ecommerce.category.model.Category;
import com.marx.ecommerce.category.repository.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(
            CategoryRepository categoryRepository,
            CategoryMapper categoryMapper) {

        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public CategoryResponse createCategory(CreateCategoryRequest request) {
        if (categoryRepository.existsByTitle(request.getTitle())) {
            throw new IllegalArgumentException("This title already exists.");
        }

        Category category = categoryMapper.toEntity(request);
        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.toResponse(savedCategory);
    }

    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        List<CategoryResponse> responses = new ArrayList<>();
        for (Category category : categories) {
            CategoryResponse response = categoryMapper.toResponse(category);
            responses.add(response);
        }
        return responses;
    }

    public CategoryResponse getCategoryById(Long id) {
        Category category = findCategoryOrThrow(id);

        return categoryMapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse updateCategory(Long id, UpdateCategoryRequest request) {
        Category category = findCategoryOrThrow(id);

        if (request.getTitle() == null && request.getDescription() == null) {
            throw new IllegalArgumentException("No fields provided for update");
        }

        updateTitle(category, request.getTitle());
        updateDescription(category, request.getDescription());

        return categoryMapper.toResponse(category);
    }

    @Transactional
    public void deleteCategory(Long id) {
       Category category = findCategoryOrThrow(id);

        categoryRepository.delete(category);
    }

    private Category findCategoryOrThrow(Long id) {
        Optional<Category> result = categoryRepository.findById(id);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Category not found");
        }

        Category category = result.get();

        return category;
    }

    private void updateTitle(Category category, String title) {
        if (title != null) {
            if (title.isBlank()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }

            if (categoryRepository.existsByTitleAndIdNot(title, category.getId())) {
                throw new IllegalArgumentException("This title already exists");
            }

            category.setTitle(title);
        }
    }

    private void updateDescription(Category category, String description) {
        if (description != null) {
            if (description.isBlank()) {
                throw new IllegalArgumentException("Description cannot be blank");
            }

            category.setDescription(description);
        }
    }
}
