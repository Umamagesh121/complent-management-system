package com.cms.controller;

import com.cms.entity.Complaint;
import com.cms.entity.User;
import com.cms.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {

        return ResponseEntity.ok(
                adminService.getDashboardStatistics()
        );
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(
                adminService.getAllUsers()
        );
    }

    @GetMapping("/complaints")
    public ResponseEntity<List<Complaint>> getAllComplaints() {

        return ResponseEntity.ok(
                adminService.getAllComplaints()
        );
    }

    @GetMapping("/recent-complaints")
    public ResponseEntity<List<Complaint>> getRecentComplaints() {

        return ResponseEntity.ok(
                adminService.getRecentComplaints()
        );
    }

    @GetMapping("/reports/category")
    public ResponseEntity<Map<String, Long>> getCategoryReport() {

        return ResponseEntity.ok(
                adminService.getCategoryReport()
        );
    }

    @GetMapping("/reports/department")
    public ResponseEntity<Map<String, Long>> getDepartmentReport() {

        return ResponseEntity.ok(
                adminService.getDepartmentReport()
        );
    }

    @GetMapping("/reports/status")
    public ResponseEntity<Map<String, Long>> getStatusReport() {

        return ResponseEntity.ok(
                adminService.getStatusReport()
        );
    }

}