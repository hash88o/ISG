package com.programchair.entity.relationships;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "research_areas")
public class ResearchArea extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String name;
    
    @Column(name = "area_code", unique = true)
    private String areaCode;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "parent_area")
    private String parentArea;
    
    @Column(name = "keywords")
    private String keywords;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // MANY-TO-MANY RELATIONSHIP with ProgramChair
    @ManyToMany(mappedBy = "researchAreas", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<ProgramChair> programChairs = new HashSet<>();
    
    // Constructors
    public ResearchArea() {}
    
    public ResearchArea(String name, String areaCode, String description) {
        this.name = name;
        this.areaCode = areaCode;
        this.description = description;
    }
    
    // Utility methods
    public void addProgramChair(ProgramChair programChair) {
        programChairs.add(programChair);
        programChair.getResearchAreas().add(this);
    }
    
    public void removeProgramChair(ProgramChair programChair) {
        programChairs.remove(programChair);
        programChair.getResearchAreas().remove(this);
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAreaCode() { return areaCode; }
    public void setAreaCode(String areaCode) { this.areaCode = areaCode; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getParentArea() { return parentArea; }
    public void setParentArea(String parentArea) { this.parentArea = parentArea; }
    
    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public Set<ProgramChair> getProgramChairs() { return programChairs; }
    public void setProgramChairs(Set<ProgramChair> programChairs) { this.programChairs = programChairs; }
}