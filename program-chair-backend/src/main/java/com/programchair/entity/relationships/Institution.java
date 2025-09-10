package com.programchair.entity.relationships;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "institutions")
public class Institution extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "institution_code", unique = true)
    private String institutionCode;
    
    @Column(name = "institution_type")
    @Enumerated(EnumType.STRING)
    private InstitutionType institutionType;
    
    @Column(name = "address")
    private String address;
    
    @Column(name = "city")
    private String city;
    
    @Column(name = "state")
    private String state;
    
    @Column(name = "country")
    private String country;
    
    @Column(name = "postal_code")
    private String postalCode;
    
    @Column(name = "website_url")
    private String websiteUrl;
    
    @Column(name = "established_year")
    private Integer establishedYear;
    
    @Column(name = "accreditation")
    private String accreditation;
    
    // ONE-TO-MANY RELATIONSHIP with ProgramChair
    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<ProgramChair> programChairs = new ArrayList<>();
    
    // Institution Type Enum
    public enum InstitutionType {
        UNIVERSITY, COLLEGE, RESEARCH_INSTITUTE, GOVERNMENT_AGENCY, PRIVATE_COMPANY, NON_PROFIT
    }
    
    // Constructors
    public Institution() {}
    
    public Institution(String name, String institutionCode, InstitutionType institutionType, 
                      String city, String country) {
        this.name = name;
        this.institutionCode = institutionCode;
        this.institutionType = institutionType;
        this.city = city;
        this.country = country;
    }
    
    // Utility methods
    public void addProgramChair(ProgramChair programChair) {
        programChairs.add(programChair);
        programChair.setInstitution(this);
    }
    
    public void removeProgramChair(ProgramChair programChair) {
        programChairs.remove(programChair);
        programChair.setInstitution(null);
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getInstitutionCode() { return institutionCode; }
    public void setInstitutionCode(String institutionCode) { this.institutionCode = institutionCode; }
    
    public InstitutionType getInstitutionType() { return institutionType; }
    public void setInstitutionType(InstitutionType institutionType) { this.institutionType = institutionType; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    
    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }
    
    public Integer getEstablishedYear() { return establishedYear; }
    public void setEstablishedYear(Integer establishedYear) { this.establishedYear = establishedYear; }
    
    public String getAccreditation() { return accreditation; }
    public void setAccreditation(String accreditation) { this.accreditation = accreditation; }
    
    public List<ProgramChair> getProgramChairs() { return programChairs; }
    public void setProgramChairs(List<ProgramChair> programChairs) { this.programChairs = programChairs; }
}