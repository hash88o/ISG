package com.programchair.controller;

import com.programchair.entity.relationships.Committee;
import com.programchair.service.CommitteeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/committees")
@CrossOrigin(origins = "http://localhost:4200")
public class CommitteeController {
    
    @Autowired
    private CommitteeService committeeService;
    
    @GetMapping
    public ResponseEntity<List<Committee>> getAllCommittees() {
        List<Committee> committees = committeeService.getAllCommittees();
        return ResponseEntity.ok(committees);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Committee> getCommitteeById(@PathVariable Long id) {
        Optional<Committee> committee = committeeService.getCommitteeById(id);
        return committee.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Committee> createCommittee(@Valid @RequestBody Committee committee) {
        Committee savedCommittee = committeeService.saveCommittee(committee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCommittee);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Committee> updateCommittee(
            @PathVariable Long id, @Valid @RequestBody Committee committee) {
        Optional<Committee> existingCommittee = committeeService.getCommitteeById(id);
        if (existingCommittee.isPresent()) {
            committee.setId(id);
            Committee updatedCommittee = committeeService.saveCommittee(committee);
            return ResponseEntity.ok(updatedCommittee);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommittee(@PathVariable Long id) {
        Optional<Committee> committee = committeeService.getCommitteeById(id);
        if (committee.isPresent()) {
            committeeService.deleteCommittee(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Committee>> getCommitteesByType(@PathVariable Committee.CommitteeType type) {
        List<Committee> committees = committeeService.getCommitteesByType(type);
        return ResponseEntity.ok(committees);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Committee>> getActiveCommittees() {
        List<Committee> committees = committeeService.getActiveCommittees();
        return ResponseEntity.ok(committees);
    }
}