package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo repo;

    public CategoryServiceImpl(CategoryRepo repo) {
        this.repo = repo;
    }

    public Category addCategory(Category category) {
        return repo.save(category);
    }

    public List<Category> getAllCategories() {
        return repo.findAll();
    }

    public Category getCategoryById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Category updateCategory(Long id, Category category) {
        category.setCategoryId(id);
        return repo.save(category);
    }

    public Page<Category> getCategoriesPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryId"));
        return repo.findAll(pageable);
    }
}
