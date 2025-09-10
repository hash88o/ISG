package com.programchair.dto;

import com.programchair.entity.relationships.Conference;
import java.time.LocalDate;

public class ConferenceCreateDTO {
    private String name;
    private String conferenceCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private String location;
    private String description;
    private Integer maxParticipants;
    private Double registrationFee;
    private Conference.ConferenceStatus status;
    private Long programChairId;

    // Default constructor
    public ConferenceCreateDTO() {
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConferenceCode() {
        return conferenceCode;
    }

    public void setConferenceCode(String conferenceCode) {
        this.conferenceCode = conferenceCode;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public Double getRegistrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(Double registrationFee) {
        this.registrationFee = registrationFee;
    }

    public Conference.ConferenceStatus getStatus() {
        return status;
    }

    public void setStatus(Conference.ConferenceStatus status) {
        this.status = status;
    }

    public Long getProgramChairId() {
        return programChairId;
    }

    public void setProgramChairId(Long programChairId) {
        this.programChairId = programChairId;
    }

    @Override
    public String toString() {
        return "ConferenceCreateDTO{" +
                "name='" + name + '\'' +
                ", conferenceCode='" + conferenceCode + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                ", maxParticipants=" + maxParticipants +
                ", registrationFee=" + registrationFee +
                ", status=" + status +
                ", programChairId=" + programChairId +
                '}';
    }
}
