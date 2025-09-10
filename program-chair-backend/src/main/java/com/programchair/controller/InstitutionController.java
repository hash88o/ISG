package com.programchair.controller;

import com.programchair.entity.relationships.Institution;
import com.programchair.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/institutions")
@CrossOrigin(origins = "http://localhost:4200")
public class InstitutionController {
    
    @Autowired
    private InstitutionService institutionService;
    
    @GetMapping
    public ResponseEntity<List<Institution>> getAllInstitutions() {
        List<Institution> institutions = institutionService.getAllInstitutions();
        return ResponseEntity.ok(institutions);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Institution> getInstitutionById(@PathVariable Long id) {
        Optional<Institution> institution = institutionService.getInstitutionById(id);
        return institution.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Institution> createInstitution(@Valid @RequestBody Institution institution) {
        Institution savedInstitution = institutionService.saveInstitution(institution);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedInstitution);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Institution> updateInstitution(
            @PathVariable Long id, @Valid @RequestBody Institution institution) {
        Optional<Institution> existingInstitution = institutionService.getInstitutionById(id);
        if (existingInstitution.isPresent()) {
            institution.setId(id);
            Institution updatedInstitution = institutionService.saveInstitution(institution);
            return ResponseEntity.ok(updatedInstitution);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstitution(@PathVariable Long id) {
        Optional<Institution> institution = institutionService.getInstitutionById(id);
        if (institution.isPresent()) {
            institutionService.deleteInstitution(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Institution>> getInstitutionsByType(@PathVariable Institution.InstitutionType type) {
        List<Institution> institutions = institutionService.getInstitutionsByType(type);
        return ResponseEntity.ok(institutions);
    }
    
    @GetMapping("/country/{country}")
    public ResponseEntity<List<Institution>> getInstitutionsByCountry(@PathVariable String country) {
        List<Institution> institutions = institutionService.getInstitutionsByCountry(country);
        return ResponseEntity.ok(institutions);
    }
}