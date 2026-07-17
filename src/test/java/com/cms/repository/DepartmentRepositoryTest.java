package com.cms.repository;

import com.cms.entity.Department;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    @DisplayName("Save Department Successfully")
    void testSaveDepartment() {

        Department department = new Department();
        department.setName("Computer Science");

        Department savedDepartment = departmentRepository.save(department);

        assertNotNull(savedDepartment.getId());
        assertEquals("Computer Science", savedDepartment.getName());
    }

    @Test
    @DisplayName("Find Department By Name")
    void testFindByName() {

        Department department = new Department();
        department.setName("Mechanical");
        departmentRepository.save(department);

        Optional<Department> result =
                departmentRepository.findByName("Mechanical");

        assertTrue(result.isPresent());
        assertEquals("Mechanical", result.get().getName());
    }

    @Test
    @DisplayName("Check Department Exists")
    void testExistsByName() {

        Department department = new Department();
        department.setName("Civil");
        departmentRepository.save(department);

        assertTrue(
                departmentRepository.existsByName("Civil")
        );
    }

    @Test
    @DisplayName("Find All Departments")
    void testFindAll() {

        Department department1 = new Department();
        department1.setName("EEE");

        Department department2 = new Department();
        department2.setName("ECE");

        departmentRepository.save(department1);
        departmentRepository.save(department2);

        List<Department> departments =
                departmentRepository.findAll();

        assertEquals(2, departments.size());
    }

    @Test
    @DisplayName("Delete Department")
    void testDeleteDepartment() {

        Department department = new Department();
        department.setName("Information Technology");

        Department saved =
                departmentRepository.save(department);

        departmentRepository.delete(saved);

        Optional<Department> result =
                departmentRepository.findById(saved.getId());

        assertFalse(result.isPresent());
    }

}