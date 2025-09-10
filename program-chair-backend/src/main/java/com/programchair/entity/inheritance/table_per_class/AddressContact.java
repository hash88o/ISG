package com.programchair.entity.inheritance.table_per_class;

import jakarta.persistence.*;

@Entity
@Table(name = "address_contacts")
public class AddressContact extends Contact {
    
    @Column(name = "street_address")
    private String streetAddress;
    
    @Column(name = "city")
    private String city;
    
    @Column(name = "state_province")
    private String stateProvince;
    
    @Column(name = "postal_code")
    private String postalCode;
    
    @Column(name = "country")
    private String country;
    
    @Column(name = "address_type")
    @Enumerated(EnumType.STRING)
    private AddressType addressType = AddressType.HOME;
    
    // Address Type Enum
    public enum AddressType {
        HOME, WORK, MAILING, BILLING, SHIPPING
    }
    
    // Constructors
    public AddressContact() {}
    
    public AddressContact(String contactValue, Boolean isPrimary, String contactLabel,
                         String streetAddress, String city, String stateProvince, 
                         String postalCode, String country, AddressType addressType) {
        super(contactValue, isPrimary, contactLabel);
        this.streetAddress = streetAddress;
        this.city = city;
        this.stateProvince = stateProvince;
        this.postalCode = postalCode;
        this.country = country;
        this.addressType = addressType;
    }
    
    @Override
    public String getContactType() {
        return "ADDRESS";
    }
    
    // Getters and Setters
    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getStateProvince() { return stateProvince; }
    public void setStateProvince(String stateProvince) { this.stateProvince = stateProvince; }
    
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public AddressType getAddressType() { return addressType; }
    public void setAddressType(AddressType addressType) { this.addressType = addressType; }
}