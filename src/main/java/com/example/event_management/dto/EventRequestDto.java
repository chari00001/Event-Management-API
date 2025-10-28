package com.example.event_management.dto;

import com.example.event_management.enums.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventRequestDto {
    
    @NotNull(message = "Event type is required")
    private EventType eventType;
    
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;
    
    @NotBlank(message = "Summary is required")
    private String summary;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotNull(message = "Start date time is required")
    private LocalDateTime startDateTime;
    
    @NotNull(message = "End date time is required")
    private LocalDateTime endDateTime;
    
    @NotNull(message = "Created by user is required")
    private Integer createdByUser;
    
    private Integer updatedByUser;
    
    private List<Long> performerIds;
}

