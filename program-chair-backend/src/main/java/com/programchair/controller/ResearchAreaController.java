package com.programchair.controller;

import com.programchair.entity.relationships.ResearchArea;
import com.programchair.service.ResearchAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/research-areas")
@CrossOrigin(origins = "http://localhost:4200")
public class ResearchAreaController {
    
    @Autowired
    private ResearchAreaService researchAreaService;
    
    @GetMapping
    public ResponseEntity<List<ResearchArea>> getAllResearchAreas() {
        List<ResearchArea> areas = researchAreaService.getAllResearchAreas();
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResearchArea> getResearchAreaById(@PathVariable Long id) {
        Optional<ResearchArea> area = researchAreaService.getResearchAreaById(id);
        return area.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ResearchArea> createResearchArea(@Valid @RequestBody ResearchArea researchArea) {
        ResearchArea savedArea = researchAreaService.saveResearchArea(researchArea);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedArea);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResearchArea> updateResearchArea(
            @PathVariable Long id, @Valid @RequestBody ResearchArea researchArea) {
        Optional<ResearchArea> existingArea = researchAreaService.getResearchAreaById(id);
        if (existingArea.isPresent()) {
            researchArea.setId(id);
            ResearchArea updatedArea = researchAreaService.saveResearchArea(researchArea);
            return ResponseEntity.ok(updatedArea);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResearchArea(@PathVariable Long id) {
        Optional<ResearchArea> area = researchAreaService.getResearchAreaById(id);
        if (area.isPresent()) {
            researchAreaService.deleteResearchArea(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<ResearchArea>> getActiveResearchAreas() {
        List<ResearchArea> areas = researchAreaService.getActiveResearchAreas();
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<ResearchArea>> searchByKeyword(@PathVariable String keyword) {
        List<ResearchArea> areas = researchAreaService.searchByKeyword(keyword);
        return ResponseEntity.ok(areas);
    }
}