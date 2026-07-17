package com.cms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cms.entity.Department;
import com.cms.entity.Role;
import com.cms.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    Optional<User> findByPhone(String phone);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByPhone(String phone);

    List<User> findByRole(Role role);

    List<User> findByDepartment(Department department);

    List<User> findByActiveTrue();

    List<User> findByActiveFalse();

    List<User> findByRoleAndActiveTrue(Role role);

}