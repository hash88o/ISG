package com.programchair.entity.relationships;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "chair_profiles")
@com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ChairProfile extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "profile_picture_url")
    private String profilePictureUrl;
    
    @Column(name = "social_linkedin")
    private String socialLinkedin;
    
    @Column(name = "social_twitter")
    private String socialTwitter;
    
    @Column(name = "social_orcid")
    private String socialOrcid;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    @Column(name = "nationality")
    private String nationality;
    
    @Column(name = "resume_url")
    private String resumeUrl;
    
    @Column(name = "publications_count")
    private Integer publicationsCount = 0;
    
    @Column(name = "awards_received", columnDefinition = "TEXT")
    private String awardsReceived;
    
    // ONE-TO-ONE RELATIONSHIP with ProgramChair
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_chair_id", unique = true)
    @com.fasterxml.jackson.annotation.JsonBackReference
    private ProgramChair programChair;
    
    // Constructors
    public ChairProfile() {}
    
    public ChairProfile(String profilePictureUrl, String socialLinkedin, String socialTwitter,
                       LocalDate dateOfBirth, String nationality) {
        this.profilePictureUrl = profilePictureUrl;
        this.socialLinkedin = socialLinkedin;
        this.socialTwitter = socialTwitter;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getProfilePictureUrl() { return profilePictureUrl; }
    public void setProfilePictureUrl(String profilePictureUrl) { this.profilePictureUrl = profilePictureUrl; }
    
    public String getSocialLinkedin() { return socialLinkedin; }
    public void setSocialLinkedin(String socialLinkedin) { this.socialLinkedin = socialLinkedin; }
    
    public String getSocialTwitter() { return socialTwitter; }
    public void setSocialTwitter(String socialTwitter) { this.socialTwitter = socialTwitter; }
    
    public String getSocialOrcid() { return socialOrcid; }
    public void setSocialOrcid(String socialOrcid) { this.socialOrcid = socialOrcid; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    
    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
    
    public Integer getPublicationsCount() { return publicationsCount; }
    public void setPublicationsCount(Integer publicationsCount) { this.publicationsCount = publicationsCount; }
    
    public String getAwardsReceived() { return awardsReceived; }
    public void setAwardsReceived(String awardsReceived) { this.awardsReceived = awardsReceived; }
    
    public ProgramChair getProgramChair() { return programChair; }
    public void setProgramChair(ProgramChair programChair) { this.programChair = programChair; }
}