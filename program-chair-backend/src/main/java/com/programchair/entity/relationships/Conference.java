package com.programchair.entity.relationships;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "conferences")
public class Conference extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "conference_code", unique = true)
    private String conferenceCode;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "location")
    private String location;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "max_participants")
    private Integer maxParticipants;

    @Column(name = "registration_fee")
    private Double registrationFee;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ConferenceStatus status = ConferenceStatus.PLANNED;

    // MANY-TO-ONE RELATIONSHIP with ProgramChair
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_chair_id")
    @JsonIgnore
    private ProgramChair programChair;

    // Conference Status Enum
    public enum ConferenceStatus {
        PLANNED, ANNOUNCED, REGISTRATION_OPEN, REGISTRATION_CLOSED, ONGOING, COMPLETED, CANCELLED
    }

    // Constructors
    public Conference() {
    }

    public Conference(String name, String conferenceCode, LocalDate startDate, LocalDate endDate, String location) {
        this.name = name;
        this.conferenceCode = conferenceCode;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public ConferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ConferenceStatus status) {
        this.status = status;
    }

    public ProgramChair getProgramChair() {
        return programChair;
    }

    public void setProgramChair(ProgramChair programChair) {
        this.programChair = programChair;
    }
}