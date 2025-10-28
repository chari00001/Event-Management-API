package com.example.event_management.service;

import com.example.event_management.dto.PerformerRequestDto;
import com.example.event_management.dto.PerformerResponseDto;
import com.example.event_management.entity.Performer;
import com.example.event_management.exception.ResourceNotFoundException;
import com.example.event_management.repository.PerformerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerformerService {
    
    private static final Logger logger = LoggerFactory.getLogger(PerformerService.class);
    private final PerformerRepository performerRepository;
    
    @Transactional
    public PerformerResponseDto createPerformer(PerformerRequestDto requestDto) {
        logger.info("Creating new performer with name: {}", requestDto.getName());
        
        Performer performer = Performer.builder()
                .name(requestDto.getName())
                .role(requestDto.getRole())
                .biography(requestDto.getBiography())
                .build();
        
        Performer savedPerformer = performerRepository.save(performer);
        logger.info("Performer created successfully with ID: {}", savedPerformer.getId());
        
        return mapToResponseDto(savedPerformer);
    }
    
    public List<PerformerResponseDto> getAllPerformers() {
        logger.info("Fetching all performers");
        return performerRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }
    
    public PerformerResponseDto getPerformerById(Long id) {
        logger.info("Fetching performer with ID: {}", id);
        Performer performer = findPerformerById(id);
        return mapToResponseDto(performer);
    }
    
    @Transactional
    public PerformerResponseDto updatePerformer(Long id, PerformerRequestDto requestDto) {
        logger.info("Updating performer with ID: {}", id);
        
        Performer performer = findPerformerById(id);
        performer.setName(requestDto.getName());
        performer.setRole(requestDto.getRole());
        performer.setBiography(requestDto.getBiography());
        
        Performer updatedPerformer = performerRepository.save(performer);
        logger.info("Performer updated successfully with ID: {}", updatedPerformer.getId());
        
        return mapToResponseDto(updatedPerformer);
    }
    
    @Transactional
    public void deletePerformer(Long id) {
        logger.info("Deleting performer with ID: {}", id);
        Performer performer = findPerformerById(id);
        performerRepository.delete(performer);
        logger.info("Performer deleted successfully with ID: {}", id);
    }
    
    private Performer findPerformerById(Long id) {
        return performerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Performer not found with id: " + id));
    }
    
    private PerformerResponseDto mapToResponseDto(Performer performer) {
        return PerformerResponseDto.builder()
                .id(performer.getId())
                .name(performer.getName())
                .role(performer.getRole())
                .biography(performer.getBiography())
                .build();
    }
}

