package com.internship.tool.config;

import com.internship.tool.entity.ComplianceRecord;
import com.internship.tool.repository.ComplianceRecordRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ComplianceRecordRepository repository;

    public DataSeeder(ComplianceRecordRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() >= 30) {
            return;
        }

        List<ComplianceRecord> records = new ArrayList<>();
        String[] statuses = {"COMPLIANT", "AT_RISK", "NON_COMPLIANT"};
        for (int i = 1; i <= 30; i++) {
            ComplianceRecord record = new ComplianceRecord();
            record.setCompanyName("Demo Company " + i);
            record.setComplianceScore(ThreadLocalRandom.current().nextInt(45, 100));
            record.setStatus(statuses[i % statuses.length]);
            records.add(record);
        }
        repository.saveAll(records);
    }
}
