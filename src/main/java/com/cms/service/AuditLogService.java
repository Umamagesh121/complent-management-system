package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.AuditLog;
import com.cms.repository.AuditLogRepository;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;


    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }


    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }


    public Optional<AuditLog> getAuditLogById(Long id) {
        return auditLogRepository.findById(id);
    }


    public List<AuditLog> getLogsByUser(Long userId) {
        return auditLogRepository.findByUserId(userId);
    }


    public List<AuditLog> getLogsByAction(String action) {
        return auditLogRepository.findByAction(action);
    }


    public List<AuditLog> getLogsByEntity(String entityName) {
        return auditLogRepository.findByEntityName(entityName);
    }


    public AuditLog saveAuditLog(AuditLog auditLog) {
        return auditLogRepository.save(auditLog);
    }


    public void deleteAuditLog(Long id) {
        auditLogRepository.deleteById(id);
    }

}