package com.example.event_management.service;

import com.example.event_management.dto.PerformerRequestDto;
import com.example.event_management.dto.PerformerResponseDto;
import com.example.event_management.entity.Performer;
import com.example.event_management.exception.ResourceNotFoundException;
import com.example.event_management.repository.PerformerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PerformerServiceTest {
    
    @Mock
    private PerformerRepository performerRepository;
    
    @InjectMocks
    private PerformerService performerService;
    
    private PerformerRequestDto performerRequestDto;
    private Performer performer;
    
    @BeforeEach
    void setUp() {
        performerRequestDto = new PerformerRequestDto();
        performerRequestDto.setName("John Doe");
        performerRequestDto.setRole("Lead Vocalist");
        performerRequestDto.setBiography("Experienced performer with 10 years in the industry");
        
        performer = Performer.builder()
                .id(1L)
                .name("John Doe")
                .role("Lead Vocalist")
                .biography("Experienced performer with 10 years in the industry")
                .build();
    }
    
    @Test
    void testCreatePerformer() {
        when(performerRepository.save(any(Performer.class))).thenReturn(performer);
        
        PerformerResponseDto result = performerService.createPerformer(performerRequestDto);
        
        assertNotNull(result);
        assertEquals(performer.getId(), result.getId());
        assertEquals(performer.getName(), result.getName());
        assertEquals(performer.getRole(), result.getRole());
        assertEquals(performer.getBiography(), result.getBiography());
        verify(performerRepository, times(1)).save(any(Performer.class));
    }
    
    @Test
    void testGetAllPerformers() {
        List<Performer> performers = new ArrayList<>();
        performers.add(performer);
        
        Performer performer2 = Performer.builder()
                .id(2L)
                .name("Jane Smith")
                .role("Guitarist")
                .biography("Professional guitarist")
                .build();
        performers.add(performer2);
        
        when(performerRepository.findAll()).thenReturn(performers);
        
        List<PerformerResponseDto> result = performerService.getAllPerformers();
        
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(performerRepository, times(1)).findAll();
    }
    
    @Test
    void testGetPerformerById_Success() {
        when(performerRepository.findById(1L)).thenReturn(Optional.of(performer));
        
        PerformerResponseDto result = performerService.getPerformerById(1L);
        
        assertNotNull(result);
        assertEquals(performer.getId(), result.getId());
        assertEquals(performer.getName(), result.getName());
        verify(performerRepository, times(1)).findById(1L);
    }
    
    @Test
    void testGetPerformerById_NotFound() {
        when(performerRepository.findById(999L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> {
            performerService.getPerformerById(999L);
        });
        
        verify(performerRepository, times(1)).findById(999L);
    }
    
    @Test
    void testUpdatePerformer_Success() {
        PerformerRequestDto updateDto = new PerformerRequestDto();
        updateDto.setName("John Updated");
        updateDto.setRole("Lead Singer");
        updateDto.setBiography("Updated biography");
        
        Performer updatedPerformer = Performer.builder()
                .id(1L)
                .name("John Updated")
                .role("Lead Singer")
                .biography("Updated biography")
                .build();
        
        when(performerRepository.findById(1L)).thenReturn(Optional.of(performer));
        when(performerRepository.save(any(Performer.class))).thenReturn(updatedPerformer);
        
        PerformerResponseDto result = performerService.updatePerformer(1L, updateDto);
        
        assertNotNull(result);
        assertEquals("John Updated", result.getName());
        assertEquals("Lead Singer", result.getRole());
        assertEquals("Updated biography", result.getBiography());
        verify(performerRepository, times(1)).findById(1L);
        verify(performerRepository, times(1)).save(any(Performer.class));
    }
    
    @Test
    void testUpdatePerformer_NotFound() {
        when(performerRepository.findById(999L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> {
            performerService.updatePerformer(999L, performerRequestDto);
        });
        
        verify(performerRepository, times(1)).findById(999L);
        verify(performerRepository, never()).save(any(Performer.class));
    }
    
    @Test
    void testDeletePerformer_Success() {
        when(performerRepository.findById(1L)).thenReturn(Optional.of(performer));
        doNothing().when(performerRepository).delete(performer);
        
        assertDoesNotThrow(() -> performerService.deletePerformer(1L));
        
        verify(performerRepository, times(1)).findById(1L);
        verify(performerRepository, times(1)).delete(performer);
    }
    
    @Test
    void testDeletePerformer_NotFound() {
        when(performerRepository.findById(999L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> {
            performerService.deletePerformer(999L);
        });
        
        verify(performerRepository, times(1)).findById(999L);
        verify(performerRepository, never()).delete(any(Performer.class));
    }
}

