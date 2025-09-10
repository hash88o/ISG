package com.programchair.entity.inheritance.joined;

import jakarta.persistence.*;

@Entity
@Table(name = "researchers")
public class Researcher extends Academic {
    
    @Column(name = "research_focus")
    private String researchFocus;
    
    @Column(name = "publications_count")
    private Integer publicationsCount = 0;
    
    @Column(name = "citations_count")
    private Integer citationsCount = 0;
    
    @Column(name = "current_projects")
    private String currentProjects;
    
    @Column(name = "lab_name")
    private String labName;
    
    @Column(name = "funding_amount")
    private Double fundingAmount;
    
    // Constructors
    public Researcher() {}
    
    public Researcher(String name, String email, String academicRank, String department, String institution,
                     String researchFocus, Integer publicationsCount, Integer citationsCount,
                     String currentProjects, String labName, Double fundingAmount) {
        super(name, email, academicRank, department, institution);
        this.researchFocus = researchFocus;
        this.publicationsCount = publicationsCount;
        this.citationsCount = citationsCount;
        this.currentProjects = currentProjects;
        this.labName = labName;
        this.fundingAmount = fundingAmount;
    }
    
    // Getters and Setters
    public String getResearchFocus() { return researchFocus; }
    public void setResearchFocus(String researchFocus) { this.researchFocus = researchFocus; }
    
    public Integer getPublicationsCount() { return publicationsCount; }
    public void setPublicationsCount(Integer publicationsCount) { this.publicationsCount = publicationsCount; }
    
    public Integer getCitationsCount() { return citationsCount; }
    public void setCitationsCount(Integer citationsCount) { this.citationsCount = citationsCount; }
    
    public String getCurrentProjects() { return currentProjects; }
    public void setCurrentProjects(String currentProjects) { this.currentProjects = currentProjects; }
    
    public String getLabName() { return labName; }
    public void setLabName(String labName) { this.labName = labName; }
    
    public Double getFundingAmount() { return fundingAmount; }
    public void setFundingAmount(Double fundingAmount) { this.fundingAmount = fundingAmount; }
}