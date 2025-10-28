package com.example.event_management.service;

import com.example.event_management.dto.EventRequestDto;
import com.example.event_management.dto.EventResponseDto;
import com.example.event_management.entity.Event;
import com.example.event_management.enums.EventType;
import com.example.event_management.exception.ResourceNotFoundException;
import com.example.event_management.repository.EventRepository;
import com.example.event_management.repository.PerformerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {
    
    @Mock
    private EventRepository eventRepository;
    
    @Mock
    private PerformerRepository performerRepository;
    
    @InjectMocks
    private EventService eventService;
    
    private EventRequestDto eventRequestDto;
    private Event event;
    
    @BeforeEach
    void setUp() {
        eventRequestDto = new EventRequestDto();
        eventRequestDto.setEventType(EventType.CONCERT);
        eventRequestDto.setName("Test Concert");
        eventRequestDto.setSummary("Test Summary");
        eventRequestDto.setDescription("Test Description");
        eventRequestDto.setStartDateTime(LocalDateTime.now().plusDays(1));
        eventRequestDto.setEndDateTime(LocalDateTime.now().plusDays(2));
        eventRequestDto.setCreatedByUser(1);
        eventRequestDto.setUpdatedByUser(1);
        eventRequestDto.setPerformerIds(new ArrayList<>());
        
        event = Event.builder()
                .id(1L)
                .eventType(EventType.CONCERT)
                .name("Test Concert")
                .summary("Test Summary")
                .description("Test Description")
                .startDateTime(LocalDateTime.now().plusDays(1))
                .endDateTime(LocalDateTime.now().plusDays(2))
                .createdByUser(1)
                .updatedByUser(1)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .performers(new HashSet<>())
                .build();
    }
    
    @Test
    void testCreateEvent() {
        when(performerRepository.findAllById(anyList())).thenReturn(new ArrayList<>());
        when(eventRepository.save(any(Event.class))).thenReturn(event);
        
        EventResponseDto response = eventService.createEvent(eventRequestDto);
        
        assertNotNull(response);
        assertEquals("Test Concert", response.getName());
        assertEquals(EventType.CONCERT, response.getEventType());
        verify(eventRepository, times(1)).save(any(Event.class));
    }
    
    @Test
    void testGetAllEvents() {
        List<Event> events = List.of(event);
        when(eventRepository.findAll()).thenReturn(events);
        
        List<EventResponseDto> responses = eventService.getAllEvents();
        
        assertNotNull(responses);
        assertEquals(1, responses.size());
        verify(eventRepository, times(1)).findAll();
    }
    
    @Test
    void testGetEventById_Success() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        
        EventResponseDto response = eventService.getEventById(1L);
        
        assertNotNull(response);
        assertEquals("Test Concert", response.getName());
        verify(eventRepository, times(1)).findById(1L);
    }
    
    @Test
    void testGetEventById_NotFound() {
        when(eventRepository.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> {
            eventService.getEventById(1L);
        });
    }
    
    @Test
    void testUpdateEvent_Success() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        when(performerRepository.findAllById(anyList())).thenReturn(new ArrayList<>());
        when(eventRepository.save(any(Event.class))).thenReturn(event);
        
        eventRequestDto.setName("Updated Concert");
        EventResponseDto response = eventService.updateEvent(1L, eventRequestDto);
        
        assertNotNull(response);
        assertEquals("Updated Concert", response.getName());
        verify(eventRepository, times(1)).save(any(Event.class));
    }
    
    @Test
    void testDeleteEvent() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        doNothing().when(eventRepository).delete(event);
        
        eventService.deleteEvent(1L);
        
        verify(eventRepository, times(1)).delete(event);
    }
}
