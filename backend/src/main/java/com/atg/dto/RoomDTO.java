package com.atg.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class RoomDTO {
    private Long roomId;
    
    @NotBlank(message = "Room name is required")
    private String name;
    
    private Integer capacity;
    private String type;
}
