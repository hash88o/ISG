package com.programchair.entity.inheritance.table_per_class;

import com.programchair.entity.base.BaseEntity;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Contact extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    
    @Column(nullable = false)
    private String contactValue;
    
    @Column(name = "is_primary")
    private Boolean isPrimary = false;
    
    @Column(name = "is_verified")
    private Boolean isVerified = false;
    
    @Column(name = "contact_label")
    private String contactLabel;
    
    // Constructors
    public Contact() {}
    
    public Contact(String contactValue, Boolean isPrimary, String contactLabel) {
        this.contactValue = contactValue;
        this.isPrimary = isPrimary;
        this.contactLabel = contactLabel;
    }
    
    // Abstract method to be implemented by subclasses
    public abstract String getContactType();
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getContactValue() { return contactValue; }
    public void setContactValue(String contactValue) { this.contactValue = contactValue; }
    
    public Boolean getIsPrimary() { return isPrimary; }
    public void setIsPrimary(Boolean isPrimary) { this.isPrimary = isPrimary; }
    
    public Boolean getIsVerified() { return isVerified; }
    public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }
    
    public String getContactLabel() { return contactLabel; }
    public void setContactLabel(String contactLabel) { this.contactLabel = contactLabel; }
}