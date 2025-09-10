package com.programchair.dto;

public class ProgramChairCreateDTO {
    private String emailId;
    private String name;
    private String phoneNo;
    private String affiliation;
    private Integer yearsOfExperience;
    private String specialization;
    private String bio;
    private Boolean isActive;

    // Default constructor
    public ProgramChairCreateDTO() {
    }

    // Getters and setters
    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAffiliation() {
        return affiliation;
    }

    public void setAffiliation(String affiliation) {
        this.affiliation = affiliation;
    }

    public Integer getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Integer yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "ProgramChairCreateDTO{" +
                "emailId='" + emailId + '\'' +
                ", name='" + name + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                ", affiliation='" + affiliation + '\'' +
                ", yearsOfExperience=" + yearsOfExperience +
                ", specialization='" + specialization + '\'' +
                ", bio='" + bio + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
