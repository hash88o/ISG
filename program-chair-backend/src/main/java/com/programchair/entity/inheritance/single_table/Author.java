package com.programchair.entity.inheritance.single_table;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("AUTHOR")
public class Author extends Person {
    
    @Column(name = "author_bio")
    private String bio;
    
    @Column(name = "research_interests")
    private String researchInterests;
    
    @Column(name = "h_index")
    private Integer hIndex;
    
    // Constructors
    public Author() {}
    
    public Author(String name, String email, String phoneNumber, String bio, String researchInterests, Integer hIndex) {
        super(name, email, phoneNumber);
        this.bio = bio;
        this.researchInterests = researchInterests;
        this.hIndex = hIndex;
    }
    
    // Getters and Setters
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public String getResearchInterests() { return researchInterests; }
    public void setResearchInterests(String researchInterests) { this.researchInterests = researchInterests; }
    
    public Integer getHIndex() { return hIndex; }
    public void setHIndex(Integer hIndex) { this.hIndex = hIndex; }
}