package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Category;
import com.cms.repository.CategoryRepository;

@Service
public class CategoryService {
public interface CategoryService {

    List<Category> getAllCategories();

    Category getCategoryById(Long id);

    Category createCategory(Category category);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

}