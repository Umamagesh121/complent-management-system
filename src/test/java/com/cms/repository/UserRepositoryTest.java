package com.cms.repository;

import com.cms.entity.Role;
import com.cms.entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Test
    @DisplayName("Save User Successfully")
    void testSaveUser() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        User user = new User();
        user.setFullName("John Doe");
        user.setEmail("john@example.com");
        user.setPassword("password123");
        user.setPhone("9876543210");
        user.setRole(role);

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("john@example.com", savedUser.getEmail());
    }

    @Test
    @DisplayName("Find User By Email")
    void testFindByEmail() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        User user = new User();
        user.setFullName("Alice");
        user.setEmail("alice@example.com");
        user.setPassword("password");
        user.setPhone("9876543211");
        user.setRole(role);

        userRepository.save(user);

        Optional<User> result = userRepository.findByEmail("alice@example.com");

        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getFullName());
    }

    @Test
    @DisplayName("Check Email Exists")
    void testExistsByEmail() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        User user = new User();
        user.setFullName("Bob");
        user.setEmail("bob@example.com");
        user.setPassword("password");
        user.setPhone("9876543212");
        user.setRole(role);

        userRepository.save(user);

        assertTrue(userRepository.existsByEmail("bob@example.com"));
    }

    @Test
    @DisplayName("Find User By ID")
    void testFindById() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        User user = new User();
        user.setFullName("David");
        user.setEmail("david@example.com");
        user.setPassword("password");
        user.setPhone("9876543213");
        user.setRole(role);

        User saved = userRepository.save(user);

        Optional<User> result = userRepository.findById(saved.getId());

        assertTrue(result.isPresent());
        assertEquals("David", result.get().getFullName());
    }

    @Test
    @DisplayName("Delete User")
    void testDeleteUser() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        User user = new User();
        user.setFullName("Kevin");
        user.setEmail("kevin@example.com");
        user.setPassword("password");
        user.setPhone("9876543214");
        user.setRole(role);

        User saved = userRepository.save(user);

        userRepository.delete(saved);

        assertFalse(userRepository.findById(saved.getId()).isPresent());
    }

}