package com.cms.repository;

import com.cms.entity.Category;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @DisplayName("Save Category Successfully")
    void testSaveCategory() {

        Category category = new Category();
        category.setName("Network");

        Category savedCategory = categoryRepository.save(category);

        assertNotNull(savedCategory.getId());
        assertEquals("Network", savedCategory.getName());
    }

    @Test
    @DisplayName("Find Category By Name")
    void testFindByName() {

        Category category = new Category();
        category.setName("Hostel");
        categoryRepository.save(category);

        Optional<Category> result =
                categoryRepository.findByName("Hostel");

        assertTrue(result.isPresent());
        assertEquals("Hostel", result.get().getName());
    }

    @Test
    @DisplayName("Check Category Exists")
    void testExistsByName() {

        Category category = new Category();
        category.setName("Transport");
        categoryRepository.save(category);

        assertTrue(categoryRepository.existsByName("Transport"));
    }

    @Test
    @DisplayName("Find All Categories")
    void testFindAll() {

        Category category1 = new Category();
        category1.setName("Library");

        Category category2 = new Category();
        category2.setName("Examination");

        categoryRepository.save(category1);
        categoryRepository.save(category2);

        List<Category> categories = categoryRepository.findAll();

        assertEquals(2, categories.size());
    }

    @Test
    @DisplayName("Delete Category")
    void testDeleteCategory() {

        Category category = new Category();
        category.setName("Sports");

        Category savedCategory = categoryRepository.save(category);

        categoryRepository.delete(savedCategory);

        Optional<Category> result =
                categoryRepository.findById(savedCategory.getId());

        assertFalse(result.isPresent());
    }

}