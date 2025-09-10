package com.programchair.entity.inheritance.single_table;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("CHAIR")
public class ChairPerson extends Person {
    
    @Column(name = "chair_id", unique = true)
    private String chairId;
    
    @Column(name = "affiliation")
    private String affiliation;
    
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
    
    @Column(name = "specialization")
    private String specialization;
    
    // Constructors
    public ChairPerson() {}
    
    public ChairPerson(String name, String email, String phoneNumber, String chairId, String affiliation, 
                       Integer yearsOfExperience, String specialization) {
        super(name, email, phoneNumber);
        this.chairId = chairId;
        this.affiliation = affiliation;
        this.yearsOfExperience = yearsOfExperience;
        this.specialization = specialization;
    }
    
    // Getters and Setters
    public String getChairId() { return chairId; }
    public void setChairId(String chairId) { this.chairId = chairId; }
    
    public String getAffiliation() { return affiliation; }
    public void setAffiliation(String affiliation) { this.affiliation = affiliation; }
    
    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}