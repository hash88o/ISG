package com.programchair.entity;

import com.programchair.entity.base.BaseEntity;
import com.programchair.entity.relationships.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "program_chairs")
@com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ProgramChair extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "chair_id", unique = true, nullable = false)
    @NotBlank(message = "Chair ID is required")
    @Size(min = 3, max = 20, message = "Chair ID must be between 3 and 20 characters")
    private String chairId;
    
    @Column(name = "email_id", unique = true, nullable = false)
    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email is required")
    private String emailId;
    
    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
    
    @Column(name = "phone_no")
    @Size(max = 15, message = "Phone number must not exceed 15 characters")
    private String phoneNo;
    
    @Column(nullable = false)
    @NotBlank(message = "Affiliation is required")
    private String affiliation;
    
    // Additional fields for a complete Program Chair entity
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
    
    @Column(name = "specialization")
    private String specialization;
    
    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // ONE-TO-ONE RELATIONSHIP: ProgramChair -> ChairProfile
    @OneToOne(mappedBy = "programChair", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private ChairProfile chairProfile;
    
    // ONE-TO-MANY RELATIONSHIP: ProgramChair -> Conferences
    @OneToMany(mappedBy = "programChair", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<Conference> conferences = new ArrayList<>();
    
    // MANY-TO-ONE RELATIONSHIP: ProgramChair -> Institution
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id")
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"programChairs", "hibernateLazyInitializer", "handler"})
    private Institution institution;
    
    // MANY-TO-MANY RELATIONSHIP: ProgramChair <-> ResearchAreas
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "chair_research_areas",
        joinColumns = @JoinColumn(name = "chair_id"),
        inverseJoinColumns = @JoinColumn(name = "research_area_id")
    )
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"programChairs", "hibernateLazyInitializer", "handler"})
    private Set<ResearchArea> researchAreas = new HashSet<>();
    
    // MANY-TO-MANY RELATIONSHIP: ProgramChair <-> Committees
    @ManyToMany(mappedBy = "programChairs", fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"programChairs", "hibernateLazyInitializer", "handler"})
    private Set<Committee> committees = new HashSet<>();
    
    // Constructors
    public ProgramChair() {}
    
    public ProgramChair(String chairId, String emailId, String name, String phoneNo, String affiliation) {
        this.chairId = chairId;
        this.emailId = emailId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.affiliation = affiliation;
    }
    
    public ProgramChair(String chairId, String emailId, String name, String phoneNo, String affiliation,
                       Integer yearsOfExperience, String specialization, String bio) {
        this.chairId = chairId;
        this.emailId = emailId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.affiliation = affiliation;
        this.yearsOfExperience = yearsOfExperience;
        this.specialization = specialization;
        this.bio = bio;
    }
    
    // Utility methods for managing relationships
    public void addConference(Conference conference) {
        conferences.add(conference);
        conference.setProgramChair(this);
    }
    
    public void removeConference(Conference conference) {
        conferences.remove(conference);
        conference.setProgramChair(null);
    }
    
    public void addResearchArea(ResearchArea researchArea) {
        researchAreas.add(researchArea);
        researchArea.getProgramChairs().add(this);
    }
    
    public void removeResearchArea(ResearchArea researchArea) {
        researchAreas.remove(researchArea);
        researchArea.getProgramChairs().remove(this);
    }
    
    public void addCommittee(Committee committee) {
        committees.add(committee);
        committee.getProgramChairs().add(this);
    }
    
    public void removeCommittee(Committee committee) {
        committees.remove(committee);
        committee.getProgramChairs().remove(this);
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getChairId() { return chairId; }
    public void setChairId(String chairId) { this.chairId = chairId; }
    
    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    
    public String getAffiliation() { return affiliation; }
    public void setAffiliation(String affiliation) { this.affiliation = affiliation; }
    
    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public ChairProfile getChairProfile() { return chairProfile; }
    public void setChairProfile(ChairProfile chairProfile) { this.chairProfile = chairProfile; }
    
    public List<Conference> getConferences() { return conferences; }
    public void setConferences(List<Conference> conferences) { this.conferences = conferences; }
    
    public Institution getInstitution() { return institution; }
    public void setInstitution(Institution institution) { this.institution = institution; }
    
    public Set<ResearchArea> getResearchAreas() { return researchAreas; }
    public void setResearchAreas(Set<ResearchArea> researchAreas) { this.researchAreas = researchAreas; }
    
    public Set<Committee> getCommittees() { return committees; }
    public void setCommittees(Set<Committee> committees) { this.committees = committees; }
    
    @Override
    public String toString() {
        return "ProgramChair{" +
                "id=" + id +
                ", chairId='" + chairId + '\'' +
                ", name='" + name + '\'' +
                ", emailId='" + emailId + '\'' +
                ", affiliation='" + affiliation + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}