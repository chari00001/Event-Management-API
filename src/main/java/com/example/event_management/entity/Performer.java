package com.example.event_management.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "performers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Performer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "role", nullable = false)
    private String role;
    
    @Column(name = "biography", nullable = false, columnDefinition = "TEXT")
    private String biography;
    
    @ManyToMany(mappedBy = "performers", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Event> events = new HashSet<>();
}

