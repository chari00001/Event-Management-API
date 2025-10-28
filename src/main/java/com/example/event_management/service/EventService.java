package com.example.event_management.service;

import com.example.event_management.dto.EventRequestDto;
import com.example.event_management.dto.EventResponseDto;
import com.example.event_management.dto.PerformerResponseDto;
import com.example.event_management.entity.Event;
import com.example.event_management.entity.Performer;
import com.example.event_management.exception.ResourceNotFoundException;
import com.example.event_management.repository.EventRepository;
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
public class EventService {
    
    private static final Logger logger = LoggerFactory.getLogger(EventService.class);
    private final EventRepository eventRepository;
    private final PerformerRepository performerRepository;
    
    @Transactional
    public EventResponseDto createEvent(EventRequestDto requestDto) {
        logger.info("Creating new event with name: {}", requestDto.getName());
        
        Event event = Event.builder()
                .eventType(requestDto.getEventType())
                .name(requestDto.getName())
                .summary(requestDto.getSummary())
                .description(requestDto.getDescription())
                .startDateTime(requestDto.getStartDateTime())
                .endDateTime(requestDto.getEndDateTime())
                .createdByUser(requestDto.getCreatedByUser())
                .updatedByUser(requestDto.getUpdatedByUser())
                .performers(fetchPerformers(requestDto.getPerformerIds()))
                .build();
        
        Event savedEvent = eventRepository.save(event);
        logger.info("Event created successfully with ID: {}", savedEvent.getId());
        
        return mapToResponseDto(savedEvent);
    }
    
    public List<EventResponseDto> getAllEvents() {
        logger.info("Fetching all events");
        return eventRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }
    
    public EventResponseDto getEventById(Long id) {
        logger.info("Fetching event with ID: {}", id);
        Event event = findEventById(id);
        return mapToResponseDto(event);
    }
    
    @Transactional
    public EventResponseDto updateEvent(Long id, EventRequestDto requestDto) {
        logger.info("Updating event with ID: {}", id);
        
        Event event = findEventById(id);
        event.setEventType(requestDto.getEventType());
        event.setName(requestDto.getName());
        event.setSummary(requestDto.getSummary());
        event.setDescription(requestDto.getDescription());
        event.setStartDateTime(requestDto.getStartDateTime());
        event.setEndDateTime(requestDto.getEndDateTime());
        event.setUpdatedByUser(requestDto.getUpdatedByUser());
        
        if (requestDto.getPerformerIds() != null) {
            event.setPerformers(fetchPerformers(requestDto.getPerformerIds()));
        }
        
        Event updatedEvent = eventRepository.save(event);
        logger.info("Event updated successfully with ID: {}", updatedEvent.getId());
        
        return mapToResponseDto(updatedEvent);
    }
    
    @Transactional
    public void deleteEvent(Long id) {
        logger.info("Deleting event with ID: {}", id);
        Event event = findEventById(id);
        eventRepository.delete(event);
        logger.info("Event deleted successfully with ID: {}", id);
    }

    @Transactional
    public EventResponseDto assignPerformersToEvent(Long eventId, List<Long> performerIds) {
        logger.info("Assigning performers to event with ID: {}", eventId);
        
        Event event = findEventById(eventId);
        event.setPerformers(fetchPerformers(performerIds));
        
        Event savedEvent = eventRepository.save(event);
        logger.info("Performers assigned successfully to event with ID: {}", eventId);
        
        return mapToResponseDto(savedEvent);
    }
    
    private Event findEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }
    
    private java.util.Set<Performer> fetchPerformers(List<Long> performerIds) {
        if (performerIds == null || performerIds.isEmpty()) {
            return new java.util.HashSet<>();
        }
        return new java.util.HashSet<>(performerRepository.findAllById(performerIds));
    }
    
    private EventResponseDto mapToResponseDto(Event event) {
        List<PerformerResponseDto> performers = event.getPerformers().stream()
                .map(performer -> PerformerResponseDto.builder()
                        .id(performer.getId())
                        .name(performer.getName())
                        .role(performer.getRole())
                        .biography(performer.getBiography())
                        .build())
                .collect(Collectors.toList());
        
        return EventResponseDto.builder()
                .id(event.getId())
                .eventType(event.getEventType())
                .name(event.getName())
                .summary(event.getSummary())
                .description(event.getDescription())
                .startDateTime(event.getStartDateTime())
                .endDateTime(event.getEndDateTime())
                .createdByUser(event.getCreatedByUser())
                .createdAt(event.getCreatedAt())
                .updatedByUser(event.getUpdatedByUser())
                .updatedAt(event.getUpdatedAt())
                .performers(performers)
                .build();
    }
}

