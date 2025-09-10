package com.programchair.repository;

import com.programchair.entity.inheritance.table_per_class.PhoneContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneContactRepository extends JpaRepository<PhoneContact, Long> {
    
    List<PhoneContact> findByCountryCode(String countryCode);
    
    List<PhoneContact> findByPhoneType(PhoneContact.PhoneType phoneType);
    
    List<PhoneContact> findByCanReceiveSms(Boolean canReceiveSms);
}