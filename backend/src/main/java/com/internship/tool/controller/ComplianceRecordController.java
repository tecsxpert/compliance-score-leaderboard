package com.internship.tool.controller;

import com.internship.tool.dto.ComplianceRecordRequest;
import com.internship.tool.entity.ComplianceRecord;
import com.internship.tool.service.ComplianceRecordService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/records")
public class ComplianceRecordController {

    private final ComplianceRecordService service;

    public ComplianceRecordController(ComplianceRecordService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<ComplianceRecord> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ComplianceRecord byId(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ComplianceRecord create(@Valid @RequestBody ComplianceRecordRequest request) {
        return service.create(request);
    }
}
