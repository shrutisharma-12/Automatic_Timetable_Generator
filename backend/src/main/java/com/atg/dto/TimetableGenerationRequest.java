package com.atg.dto;

import lombok.Data;
import java.util.List;

@Data
public class TimetableGenerationRequest {
    private List<Long> classIds;
    private String semester;
    private Integer year;
    private String startTime; // e.g., "09:00"
    private String endTime;   // e.g., "17:00"
    private Integer periodDuration; // in minutes, e.g., 60
    private List<String> workingDays; // e.g., ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
}
