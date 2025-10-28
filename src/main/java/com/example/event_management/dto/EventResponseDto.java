package com.example.event_management.dto;

import com.example.event_management.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventResponseDto {
    
    private Long id;
    private EventType eventType;
    private String name;
    private String summary;
    private String description;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private Integer createdByUser;
    private LocalDateTime createdAt;
    private Integer updatedByUser;
    private LocalDateTime updatedAt;
    private List<PerformerResponseDto> performers;
}

