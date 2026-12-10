package com.marx.ecommerce.category.repository;

import com.marx.ecommerce.category.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByTitle(String title);
    boolean existsByTitleAndIdNot(String title, Long id);

}
