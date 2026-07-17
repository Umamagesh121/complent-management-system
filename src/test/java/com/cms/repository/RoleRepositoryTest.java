package com.cms.repository;

import com.cms.entity.Role;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    @DisplayName("Save Role Successfully")
    void testSaveRole() {

        Role role = new Role();
        role.setName("ROLE_USER");

        Role savedRole = roleRepository.save(role);

        assertNotNull(savedRole.getId());
        assertEquals("ROLE_USER", savedRole.getName());
    }

    @Test
    @DisplayName("Find Role By Name")
    void testFindByName() {

        Role role = new Role();
        role.setName("ROLE_ADMIN");
        roleRepository.save(role);

        Optional<Role> result = roleRepository.findByName("ROLE_ADMIN");

        assertTrue(result.isPresent());
        assertEquals("ROLE_ADMIN", result.get().getName());
    }

    @Test
    @DisplayName("Check Role Exists")
    void testExistsByName() {

        Role role = new Role();
        role.setName("ROLE_MANAGER");
        roleRepository.save(role);

        boolean exists = roleRepository.existsByName("ROLE_MANAGER");

        assertTrue(exists);
    }
}