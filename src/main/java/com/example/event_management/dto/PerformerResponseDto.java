package com.example.event_management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformerResponseDto {
    
    private Long id;
    private String name;
    private String role;
    private String biography;
}

