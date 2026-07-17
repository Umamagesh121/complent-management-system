package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Department;
import com.cms.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;


    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }


    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }


    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }


    public Optional<Department> getDepartmentByName(String name) {
        return departmentRepository.findByName(name);
    }


    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }


    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }


    public boolean existsByName(String name) {
        return departmentRepository.existsByName(name);
    }

}