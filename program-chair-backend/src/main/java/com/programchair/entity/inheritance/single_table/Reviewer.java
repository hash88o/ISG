package com.programchair.entity.inheritance.single_table;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("REVIEWER")
public class Reviewer extends Person {
    
    @Column(name = "expertise_area")
    private String expertiseArea;
    
    @Column(name = "reviews_completed")
    private Integer reviewsCompleted = 0;
    
    @Column(name = "average_rating")
    private Double averageRating;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Constructors
    public Reviewer() {}
    
    public Reviewer(String name, String email, String phoneNumber, String expertiseArea) {
        super(name, email, phoneNumber);
        this.expertiseArea = expertiseArea;
    }
    
    // Getters and Setters
    public String getExpertiseArea() { return expertiseArea; }
    public void setExpertiseArea(String expertiseArea) { this.expertiseArea = expertiseArea; }
    
    public Integer getReviewsCompleted() { return reviewsCompleted; }
    public void setReviewsCompleted(Integer reviewsCompleted) { this.reviewsCompleted = reviewsCompleted; }
    
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}