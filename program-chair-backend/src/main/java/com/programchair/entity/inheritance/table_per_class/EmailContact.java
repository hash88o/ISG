package com.programchair.entity.inheritance.table_per_class;

import jakarta.persistence.*;

@Entity
@Table(name = "email_contacts")
public class EmailContact extends Contact {
    
    @Column(name = "email_provider")
    private String emailProvider;
    
    @Column(name = "is_business_email")
    private Boolean isBusinessEmail = false;
    
    @Column(name = "auto_forward")
    private Boolean autoForward = false;
    
    // Constructors
    public EmailContact() {}
    
    public EmailContact(String contactValue, Boolean isPrimary, String contactLabel, 
                       String emailProvider, Boolean isBusinessEmail) {
        super(contactValue, isPrimary, contactLabel);
        this.emailProvider = emailProvider;
        this.isBusinessEmail = isBusinessEmail;
    }
    
    @Override
    public String getContactType() {
        return "EMAIL";
    }
    
    // Getters and Setters
    public String getEmailProvider() { return emailProvider; }
    public void setEmailProvider(String emailProvider) { this.emailProvider = emailProvider; }
    
    public Boolean getIsBusinessEmail() { return isBusinessEmail; }
    public void setIsBusinessEmail(Boolean isBusinessEmail) { this.isBusinessEmail = isBusinessEmail; }
    
    public Boolean getAutoForward() { return autoForward; }
    public void setAutoForward(Boolean autoForward) { this.autoForward = autoForward; }
}