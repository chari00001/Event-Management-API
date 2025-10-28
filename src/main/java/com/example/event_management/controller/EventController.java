package com.example.event_management.controller;

import com.example.event_management.dto.EventRequestDto;
import com.example.event_management.dto.EventResponseDto;
import com.example.event_management.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

  private final EventService eventService;

  @PostMapping
  public ResponseEntity<EventResponseDto> createEvent(@Valid @RequestBody EventRequestDto requestDto) {
    EventResponseDto response = eventService.createEvent(requestDto);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<EventResponseDto>> getAllEvents() {
    List<EventResponseDto> events = eventService.getAllEvents();
    return ResponseEntity.ok(events);
  }

  @GetMapping("/{id}")
  public ResponseEntity<EventResponseDto> getEventById(@PathVariable Long id) {
    EventResponseDto event = eventService.getEventById(id);
    return ResponseEntity.ok(event);
  }

  @PutMapping("/{id}")
  public ResponseEntity<EventResponseDto> updateEvent(
      @PathVariable Long id,
      @Valid @RequestBody EventRequestDto requestDto) {
    EventResponseDto event = eventService.updateEvent(id, requestDto);
    return ResponseEntity.ok(event);
  }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/performers")
    public ResponseEntity<EventResponseDto> assignPerformersToEvent(
            @PathVariable Long id,
            @RequestBody Map<String, List<Long>> request) {
        List<Long> performerIds = request.get("performerIds");
        EventResponseDto event = eventService.assignPerformersToEvent(id, performerIds);
        return ResponseEntity.ok(event);
    }
}
