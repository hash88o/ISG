package com.programchair.entity.inheritance.table_per_class;

import jakarta.persistence.*;

@Entity
@Table(name = "phone_contacts")
public class PhoneContact extends Contact {
    
    @Column(name = "country_code")
    private String countryCode;
    
    @Column(name = "phone_type")
    @Enumerated(EnumType.STRING)
    private PhoneType phoneType = PhoneType.MOBILE;
    
    @Column(name = "can_receive_sms")
    private Boolean canReceiveSms = true;
    
    @Column(name = "best_time_to_call")
    private String bestTimeToCall;
    
    // Phone Type Enum
    public enum PhoneType {
        MOBILE, LANDLINE, FAX, WORK, HOME
    }
    
    // Constructors
    public PhoneContact() {}
    
    public PhoneContact(String contactValue, Boolean isPrimary, String contactLabel,
                       String countryCode, PhoneType phoneType, Boolean canReceiveSms) {
        super(contactValue, isPrimary, contactLabel);
        this.countryCode = countryCode;
        this.phoneType = phoneType;
        this.canReceiveSms = canReceiveSms;
    }
    
    @Override
    public String getContactType() {
        return "PHONE";
    }
    
    // Getters and Setters
    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }
    
    public PhoneType getPhoneType() { return phoneType; }
    public void setPhoneType(PhoneType phoneType) { this.phoneType = phoneType; }
    
    public Boolean getCanReceiveSms() { return canReceiveSms; }
    public void setCanReceiveSms(Boolean canReceiveSms) { this.canReceiveSms = canReceiveSms; }
    
    public String getBestTimeToCall() { return bestTimeToCall; }
    public void setBestTimeToCall(String bestTimeToCall) { this.bestTimeToCall = bestTimeToCall; }
}