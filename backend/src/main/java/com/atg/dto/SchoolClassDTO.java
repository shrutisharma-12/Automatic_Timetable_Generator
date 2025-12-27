package com.atg.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class SchoolClassDTO {
    private Long classId;
    
    @NotBlank(message = "Class name is required")
    private String name;
    
    private Integer studentCount;
    private String section;
}
