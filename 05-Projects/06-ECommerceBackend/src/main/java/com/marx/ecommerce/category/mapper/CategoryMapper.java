package com.marx.ecommerce.category.mapper;

import com.marx.ecommerce.category.dto.CategoryResponse;
import com.marx.ecommerce.category.dto.CreateCategoryRequest;
import com.marx.ecommerce.category.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CreateCategoryRequest request) {
        return new Category(request.getTitle(), request.getDescription());
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getTitle(),
                category.getDescription()
        );
    }
}
