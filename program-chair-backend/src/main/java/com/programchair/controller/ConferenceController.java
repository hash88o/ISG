package com.programchair.controller;

import com.programchair.entity.relationships.Conference;
import com.programchair.service.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/conferences")
@CrossOrigin(origins = "http://localhost:4200")
public class ConferenceController {
    
    @Autowired
    private ConferenceService conferenceService;
    
    @GetMapping
    public ResponseEntity<List<Conference>> getAllConferences() {
        List<Conference> conferences = conferenceService.getAllConferences();
        return ResponseEntity.ok(conferences);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Conference> getConferenceById(@PathVariable Long id) {
        Optional<Conference> conference = conferenceService.getConferenceById(id);
        return conference.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Conference> createConference(@Valid @RequestBody Conference conference) {
        Conference savedConference = conferenceService.saveConference(conference);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedConference);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Conference> updateConference(
            @PathVariable Long id, @Valid @RequestBody Conference conference) {
        Optional<Conference> existingConference = conferenceService.getConferenceById(id);
        if (existingConference.isPresent()) {
            conference.setId(id);
            Conference updatedConference = conferenceService.saveConference(conference);
            return ResponseEntity.ok(updatedConference);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConference(@PathVariable Long id) {
        Optional<Conference> conference = conferenceService.getConferenceById(id);
        if (conference.isPresent()) {
            conferenceService.deleteConference(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/upcoming")
    public ResponseEntity<List<Conference>> getUpcomingConferences() {
        List<Conference> conferences = conferenceService.getUpcomingConferences();
        return ResponseEntity.ok(conferences);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Conference>> getConferencesByStatus(@PathVariable Conference.ConferenceStatus status) {
        List<Conference> conferences = conferenceService.getConferencesByStatus(status);
        return ResponseEntity.ok(conferences);
    }
    
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Conference>> getConferencesByLocation(@PathVariable String location) {
        List<Conference> conferences = conferenceService.getConferencesByLocation(location);
        return ResponseEntity.ok(conferences);
    }
}