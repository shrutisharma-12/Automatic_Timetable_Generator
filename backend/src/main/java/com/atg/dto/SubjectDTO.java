package com.atg.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class SubjectDTO {
    private Long subjectId;
    
    @NotBlank(message = "Subject name is required")
    private String name;
    
    @NotNull(message = "Hours per week is required")
    private Integer hoursPerWeek;
    
    private String code;
}
