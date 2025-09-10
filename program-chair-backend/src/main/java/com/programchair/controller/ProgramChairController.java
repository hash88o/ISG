package com.programchair.controller;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.relationships.*;
import com.programchair.service.ProgramChairService;
import com.programchair.dto.ProgramChairCreateDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/program-chairs")
@CrossOrigin(origins = "http://localhost:4200")
public class ProgramChairController {

    @Autowired
    private ProgramChairService programChairService;

    // GET all program chairs
    @GetMapping
    public ResponseEntity<List<ProgramChair>> getAllProgramChairs() {
        List<ProgramChair> chairs = programChairService.getAllProgramChairs();
        return ResponseEntity.ok(chairs);
    }

    // GET program chair by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProgramChair> getProgramChairById(@PathVariable Long id) {
        Optional<ProgramChair> chair = programChairService.getProgramChairById(id);
        return chair.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET program chair by chair ID
    @GetMapping("/chair-id/{chairId}")
    public ResponseEntity<ProgramChair> getProgramChairByChairId(@PathVariable String chairId) {
        Optional<ProgramChair> chair = programChairService.getProgramChairByChairId(chairId);
        return chair.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET program chair by email
    @GetMapping("/email/{email}")
    public ResponseEntity<ProgramChair> getProgramChairByEmail(@PathVariable String email) {
        Optional<ProgramChair> chair = programChairService.getProgramChairByEmail(email);
        return chair.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Test endpoint
    @PostMapping("/test")
    public ResponseEntity<String> testEndpoint(@RequestBody String testData) {
        System.out.println("Test endpoint received: " + testData);
        return ResponseEntity.ok("Received: " + testData);
    }

    // POST create new program chair using DTO
    @PostMapping("/create")
    public ResponseEntity<ProgramChair> createProgramChairWithDTO(@RequestBody ProgramChairCreateDTO dto) {
        try {
            System.out.println("Received DTO: " + dto);

            // Convert DTO to entity
            ProgramChair programChair = new ProgramChair();
            programChair.setEmailId(dto.getEmailId());
            programChair.setName(dto.getName());
            programChair.setPhoneNo(dto.getPhoneNo());
            programChair.setAffiliation(dto.getAffiliation());
            programChair.setYearsOfExperience(dto.getYearsOfExperience());
            programChair.setSpecialization(dto.getSpecialization());
            programChair.setBio(dto.getBio());
            programChair.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);

            ProgramChair savedChair = programChairService.saveProgramChair(programChair);
            System.out.println("Saved program chair: " + savedChair);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedChair);
        } catch (Exception e) {
            System.err.println("Error creating program chair: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // POST create new program chair
    @PostMapping
    public ResponseEntity<ProgramChair> createProgramChair(@RequestBody ProgramChair programChair) {
        try {
            System.out.println("Received program chair: " + programChair);
            ProgramChair savedChair = programChairService.saveProgramChair(programChair);
            System.out.println("Saved program chair: " + savedChair);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedChair);
        } catch (Exception e) {
            System.err.println("Error creating program chair: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // POST create program chair with profile (ONE-TO-ONE example)
    @PostMapping("/with-profile")
    public ResponseEntity<ProgramChair> createProgramChairWithProfile(
            @Valid @RequestBody ProgramChairWithProfileRequest request) {
        try {
            ProgramChair chair = programChairService.createProgramChairWithProfile(
                    request.getProgramChair(), request.getChairProfile());
            return ResponseEntity.status(HttpStatus.CREATED).body(chair);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT update program chair
    @PutMapping("/{id}")
    public ResponseEntity<ProgramChair> updateProgramChair(
            @PathVariable Long id, @Valid @RequestBody ProgramChair programChair) {
        Optional<ProgramChair> existingChair = programChairService.getProgramChairById(id);
        if (existingChair.isPresent()) {
            programChair.setId(id);
            ProgramChair updatedChair = programChairService.updateProgramChair(programChair);
            return ResponseEntity.ok(updatedChair);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE program chair
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgramChair(@PathVariable Long id) {
        Optional<ProgramChair> chair = programChairService.getProgramChairById(id);
        if (chair.isPresent()) {
            programChairService.deleteProgramChair(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // RELATIONSHIP ENDPOINTS

    // POST add conference to chair (ONE-TO-MANY example)
    @PostMapping("/{chairId}/conferences")
    public ResponseEntity<Conference> addConferenceToChair(
            @PathVariable Long chairId, @Valid @RequestBody Conference conference) {
        try {
            Conference savedConference = programChairService.addConferenceToChair(chairId, conference);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedConference);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT assign chair to institution (MANY-TO-ONE example)
    @PutMapping("/{chairId}/institution/{institutionId}")
    public ResponseEntity<ProgramChair> assignChairToInstitution(
            @PathVariable Long chairId, @PathVariable Long institutionId) {
        try {
            ProgramChair updatedChair = programChairService.assignChairToInstitution(chairId, institutionId);
            return ResponseEntity.ok(updatedChair);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // POST add research area to chair (MANY-TO-MANY example)
    @PostMapping("/{chairId}/research-areas/{researchAreaId}")
    public ResponseEntity<ProgramChair> addResearchAreaToChair(
            @PathVariable Long chairId, @PathVariable Long researchAreaId) {
        try {
            ProgramChair updatedChair = programChairService.addResearchAreaToChair(chairId, researchAreaId);
            return ResponseEntity.ok(updatedChair);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // POST add chair to committee (MANY-TO-MANY example)
    @PostMapping("/{chairId}/committees/{committeeId}")
    public ResponseEntity<ProgramChair> addChairToCommittee(
            @PathVariable Long chairId, @PathVariable Long committeeId) {
        try {
            ProgramChair updatedChair = programChairService.addChairToCommittee(chairId, committeeId);
            return ResponseEntity.ok(updatedChair);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // QUERY ENDPOINTS

    // GET chairs by affiliation
    @GetMapping("/by-affiliation/{affiliation}")
    public ResponseEntity<List<ProgramChair>> getChairsByAffiliation(@PathVariable String affiliation) {
        List<ProgramChair> chairs = programChairService.getChairsByAffiliation(affiliation);
        return ResponseEntity.ok(chairs);
    }

    // GET active chairs
    @GetMapping("/active")
    public ResponseEntity<List<ProgramChair>> getActiveChairs() {
        List<ProgramChair> chairs = programChairService.getActiveChairs();
        return ResponseEntity.ok(chairs);
    }

    // GET chairs by minimum experience
    @GetMapping("/experience/{minYears}")
    public ResponseEntity<List<ProgramChair>> getChairsByExperience(@PathVariable Integer minYears) {
        List<ProgramChair> chairs = programChairService.getChairsByExperience(minYears);
        return ResponseEntity.ok(chairs);
    }

    // GET chairs by research area
    @GetMapping("/research-area/{areaName}")
    public ResponseEntity<List<ProgramChair>> getChairsByResearchArea(@PathVariable String areaName) {
        List<ProgramChair> chairs = programChairService.getChairsByResearchArea(areaName);
        return ResponseEntity.ok(chairs);
    }

    // GET chairs by institution
    @GetMapping("/institution/{institutionName}")
    public ResponseEntity<List<ProgramChair>> getChairsByInstitution(@PathVariable String institutionName) {
        List<ProgramChair> chairs = programChairService.getChairsByInstitution(institutionName);
        return ResponseEntity.ok(chairs);
    }

    // STATISTICS ENDPOINTS

    // GET active chairs count
    @GetMapping("/statistics/active-count")
    public ResponseEntity<Long> getActiveChairsCount() {
        Long count = programChairService.getActiveChairsCount();
        return ResponseEntity.ok(count);
    }

    // GET conferences count by chair
    @GetMapping("/{chairId}/statistics/conferences-count")
    public ResponseEntity<Long> getConferencesCountByChair(@PathVariable Long chairId) {
        Long count = programChairService.getConferencesCountByChair(chairId);
        return ResponseEntity.ok(count);
    }

    // Inner class for request body
    public static class ProgramChairWithProfileRequest {
        private ProgramChair programChair;
        private ChairProfile chairProfile;

        // Getters and setters
        public ProgramChair getProgramChair() {
            return programChair;
        }

        public void setProgramChair(ProgramChair programChair) {
            this.programChair = programChair;
        }

        public ChairProfile getChairProfile() {
            return chairProfile;
        }

        public void setChairProfile(ChairProfile chairProfile) {
            this.chairProfile = chairProfile;
        }
    }
}