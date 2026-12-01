package com.marx.ecommerce.category.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String title;

    @NotBlank
    @Size(max = 1000)
    @Column(nullable = false, length = 1000)
    private String description;

    protected Category() {

    }

    public Category(String title, String description) {
        setTitle(title);
        setDescription(description);
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
    //------------------------------------------------------------------

    public void setTitle(String title) {
        validateTitle(title);
        this.title = title;
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }
    //------------------------------------------------------------------

    private static void validateTitle(String title) {
        if (title == null || title.isBlank() || title.length() > 100) {
            throw new IllegalArgumentException(
                    "Title must not be blank and must be at most 100 characters."
            );
        }
    }

    private static void validateDescription(String description) {
        if (description == null || description.isBlank() || description.length() > 1000) {
            throw new IllegalArgumentException(
                    "Description must not be blank and must be at most 1000 characters"
            );
        }
    }

}
