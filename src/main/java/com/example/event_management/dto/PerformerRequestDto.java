package com.example.event_management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PerformerRequestDto {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Role is required")
    private String role;
    
    @NotBlank(message = "Biography is required")
    private String biography;
}

