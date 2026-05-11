package com.internship.tool.service;

import com.internship.tool.dto.ComplianceRecordRequest;
import com.internship.tool.entity.ComplianceRecord;
import com.internship.tool.exception.NotFoundException;
import com.internship.tool.repository.ComplianceRecordRepository;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ComplianceRecordService {

    private final ComplianceRecordRepository repository;

    public ComplianceRecordService(ComplianceRecordRepository repository) {
        this.repository = repository;
    }

    @Cacheable(cacheNames = "records", key = "'all'")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<ComplianceRecord> findAll() {
        return repository.findAll();
    }

    @Cacheable(cacheNames = "records", key = "#id")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ComplianceRecord findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Record not found: " + id));
    }

    @CacheEvict(cacheNames = "records", allEntries = true)
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ComplianceRecord create(ComplianceRecordRequest request) {   
        ComplianceRecord record = new ComplianceRecord();
        record.setCompanyName(request.companyName().trim());
        record.setComplianceScore(request.complianceScore());
        record.setStatus(request.status().trim().toUpperCase());
        return repository.save(record);
    }
}
