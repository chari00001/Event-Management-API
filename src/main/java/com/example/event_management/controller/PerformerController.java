package com.example.event_management.controller;

import com.example.event_management.dto.PerformerRequestDto;
import com.example.event_management.dto.PerformerResponseDto;
import com.example.event_management.service.PerformerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performers")
@RequiredArgsConstructor
public class PerformerController {

  private final PerformerService performerService;

  @PostMapping
  public ResponseEntity<PerformerResponseDto> createPerformer(@Valid @RequestBody PerformerRequestDto requestDto) {
    PerformerResponseDto performer = performerService.createPerformer(requestDto);
    return new ResponseEntity<>(performer, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<PerformerResponseDto>> getAllPerformers() {
    List<PerformerResponseDto> performers = performerService.getAllPerformers();
    return ResponseEntity.ok(performers);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PerformerResponseDto> getPerformerById(@PathVariable Long id) {
    PerformerResponseDto performer = performerService.getPerformerById(id);
    return ResponseEntity.ok(performer);
  }

  @PutMapping("/{id}")
  public ResponseEntity<PerformerResponseDto> updatePerformer(
      @PathVariable Long id,
      @Valid @RequestBody PerformerRequestDto requestDto) {
    PerformerResponseDto performer = performerService.updatePerformer(id, requestDto);
    return ResponseEntity.ok(performer);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePerformer(@PathVariable Long id) {
    performerService.deletePerformer(id);
    return ResponseEntity.noContent().build();
  }
}
