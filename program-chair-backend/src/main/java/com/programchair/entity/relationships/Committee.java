package com.programchair.entity.relationships;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "committees")
public class Committee extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "committee_code", unique = true)
    private String committeeCode;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "formation_date")
    private LocalDate formationDate;
    
    @Column(name = "dissolution_date")
    private LocalDate dissolutionDate;
    
    @Column(name = "committee_type")
    @Enumerated(EnumType.STRING)
    private CommitteeType committeeType;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    @Column(name = "meeting_frequency")
    private String meetingFrequency;
    
    // MANY-TO-MANY RELATIONSHIP with ProgramChair
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "committee_program_chairs",
        joinColumns = @JoinColumn(name = "committee_id"),
        inverseJoinColumns = @JoinColumn(name = "program_chair_id")
    )
    @JsonIgnore
    private Set<ProgramChair> programChairs = new HashSet<>();
    
    // Committee Type Enum
    public enum CommitteeType {
        TECHNICAL, ORGANIZING, REVIEW, ADVISORY, STEERING, EDITORIAL
    }
    
    // Constructors
    public Committee() {}
    
    public Committee(String name, String committeeCode, String description, CommitteeType committeeType) {
        this.name = name;
        this.committeeCode = committeeCode;
        this.description = description;
        this.committeeType = committeeType;
    }
    
    // Utility methods
    public void addProgramChair(ProgramChair programChair) {
        programChairs.add(programChair);
        programChair.getCommittees().add(this);
    }
    
    public void removeProgramChair(ProgramChair programChair) {
        programChairs.remove(programChair);
        programChair.getCommittees().remove(this);
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCommitteeCode() { return committeeCode; }
    public void setCommitteeCode(String committeeCode) { this.committeeCode = committeeCode; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDate getFormationDate() { return formationDate; }
    public void setFormationDate(LocalDate formationDate) { this.formationDate = formationDate; }
    
    public LocalDate getDissolutionDate() { return dissolutionDate; }
    public void setDissolutionDate(LocalDate dissolutionDate) { this.dissolutionDate = dissolutionDate; }
    
    public CommitteeType getCommitteeType() { return committeeType; }
    public void setCommitteeType(CommitteeType committeeType) { this.committeeType = committeeType; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public String getMeetingFrequency() { return meetingFrequency; }
    public void setMeetingFrequency(String meetingFrequency) { this.meetingFrequency = meetingFrequency; }
    
    public Set<ProgramChair> getProgramChairs() { return programChairs; }
    public void setProgramChairs(Set<ProgramChair> programChairs) { this.programChairs = programChairs; }
}