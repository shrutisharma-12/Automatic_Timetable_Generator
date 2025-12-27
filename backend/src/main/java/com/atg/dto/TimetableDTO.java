package com.atg.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;

@Data
public class TimetableDTO {
    private Long timetableId;
    
    @NotNull(message = "Class ID is required")
    private Long classId;
    
    @NotNull(message = "Subject ID is required")
    private Long subjectId;
    
    @NotNull(message = "Teacher ID is required")
    private Long teacherId;
    
    @NotNull(message = "Room ID is required")
    private Long roomId;
    
    @NotNull(message = "Day is required")
    private String day;
    
    @NotNull(message = "Start time is required")
    private LocalTime startTime;
    
    @NotNull(message = "End time is required")
    private LocalTime endTime;
    
    private String semester;
    private Integer year;
    
    // Additional fields for display
    private String className;
    private String subjectName;
    private String teacherName;
    private String roomName;
}
