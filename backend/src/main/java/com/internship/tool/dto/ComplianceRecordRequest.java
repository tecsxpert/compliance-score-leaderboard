package com.internship.tool.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ComplianceRecordRequest(
        @NotBlank @Size(max = 140) String companyName,
        @Min(0) @Max(100) Integer complianceScore,
        @NotBlank @Size(max = 30) String status
) {
}
