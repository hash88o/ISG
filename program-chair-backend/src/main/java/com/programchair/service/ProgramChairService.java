package com.programchair.service;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.relationships.*;
import com.programchair.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@Transactional
public class ProgramChairService {

    @Autowired
    private ProgramChairRepository programChairRepository;

    @Autowired
    private ChairProfileRepository chairProfileRepository;

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private ResearchAreaRepository researchAreaRepository;

    @Autowired
    private CommitteeRepository committeeRepository;

    // CRUD Operations
    public List<ProgramChair> getAllProgramChairs() {
        return programChairRepository.findAll();
    }

    public Optional<ProgramChair> getProgramChairById(Long id) {
        return programChairRepository.findById(id);
    }

    public Optional<ProgramChair> getProgramChairByChairId(String chairId) {
        return programChairRepository.findByChairId(chairId);
    }

    public Optional<ProgramChair> getProgramChairByEmail(String email) {
        return programChairRepository.findByEmailId(email);
    }

    public ProgramChair saveProgramChair(ProgramChair programChair) {
        // Auto-generate chairId if not provided
        if (programChair.getChairId() == null || programChair.getChairId().trim().isEmpty()) {
            programChair.setChairId(generateChairId());
        }
        return programChairRepository.save(programChair);
    }

    private String generateChairId() {
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        return "PC" + uuid;
    }

    public ProgramChair updateProgramChair(ProgramChair programChair) {
        return programChairRepository.save(programChair);
    }

    public void deleteProgramChair(Long id) {
        programChairRepository.deleteById(id);
    }

    // Business Logic Methods

    // ONE-TO-ONE: Create chair with profile
    public ProgramChair createProgramChairWithProfile(ProgramChair programChair, ChairProfile profile) {
        // Save the program chair first
        ProgramChair savedChair = programChairRepository.save(programChair);

        // Set up one-to-one relationship
        profile.setProgramChair(savedChair);
        chairProfileRepository.save(profile);

        savedChair.setChairProfile(profile);
        return savedChair;
    }

    // ONE-TO-MANY: Add conference to program chair
    public Conference addConferenceToChair(Long chairId, Conference conference) {
        Optional<ProgramChair> chairOpt = programChairRepository.findById(chairId);
        if (chairOpt.isPresent()) {
            ProgramChair chair = chairOpt.get();
            chair.addConference(conference);
            programChairRepository.save(chair);
            return conference;
        }
        throw new RuntimeException("Program Chair not found with id: " + chairId);
    }

    // MANY-TO-ONE: Assign chair to institution
    public ProgramChair assignChairToInstitution(Long chairId, Long institutionId) {
        Optional<ProgramChair> chairOpt = programChairRepository.findById(chairId);
        Optional<Institution> institutionOpt = institutionRepository.findById(institutionId);

        if (chairOpt.isPresent() && institutionOpt.isPresent()) {
            ProgramChair chair = chairOpt.get();
            Institution institution = institutionOpt.get();

            chair.setInstitution(institution);
            institution.addProgramChair(chair);

            return programChairRepository.save(chair);
        }
        throw new RuntimeException("Program Chair or Institution not found");
    }

    // MANY-TO-MANY: Add research area to chair
    public ProgramChair addResearchAreaToChair(Long chairId, Long researchAreaId) {
        Optional<ProgramChair> chairOpt = programChairRepository.findById(chairId);
        Optional<ResearchArea> areaOpt = researchAreaRepository.findById(researchAreaId);

        if (chairOpt.isPresent() && areaOpt.isPresent()) {
            ProgramChair chair = chairOpt.get();
            ResearchArea area = areaOpt.get();

            chair.addResearchArea(area);
            return programChairRepository.save(chair);
        }
        throw new RuntimeException("Program Chair or Research Area not found");
    }

    // MANY-TO-MANY: Add chair to committee
    public ProgramChair addChairToCommittee(Long chairId, Long committeeId) {
        Optional<ProgramChair> chairOpt = programChairRepository.findById(chairId);
        Optional<Committee> committeeOpt = committeeRepository.findById(committeeId);

        if (chairOpt.isPresent() && committeeOpt.isPresent()) {
            ProgramChair chair = chairOpt.get();
            Committee committee = committeeOpt.get();

            chair.addCommittee(committee);
            return programChairRepository.save(chair);
        }
        throw new RuntimeException("Program Chair or Committee not found");
    }

    // Query Methods
    public List<ProgramChair> getChairsByAffiliation(String affiliation) {
        return programChairRepository.findByAffiliation(affiliation);
    }

    public List<ProgramChair> getActiveChairs() {
        return programChairRepository.findByIsActive(true);
    }

    public List<ProgramChair> getChairsByExperience(Integer minYears) {
        return programChairRepository.findByMinimumExperience(minYears);
    }

    public List<ProgramChair> getChairsByResearchArea(String areaName) {
        return programChairRepository.findByResearchAreaName(areaName);
    }

    public List<ProgramChair> getChairsByInstitution(String institutionName) {
        return programChairRepository.findByInstitutionName(institutionName);
    }

    // Statistics Methods
    public Long getActiveChairsCount() {
        return programChairRepository.countActiveChairs();
    }

    public Long getConferencesCountByChair(Long chairId) {
        return programChairRepository.countConferencesByChair(chairId);
    }
}