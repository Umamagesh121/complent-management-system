package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Role;
import com.cms.repository.RoleRepository;

@Service
public class RoleService {

    private final RoleRepository roleRepository;


    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }


    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }


    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }


    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByName(name);
    }


    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }


    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

}