package com.internship.tool.repository;

import com.internship.tool.entity.ComplianceRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord, Long> {
    List<ComplianceRecord> findByStatusIgnoreCase(String status);
}
