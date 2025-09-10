package com.programchair.repository;

import com.programchair.entity.inheritance.table_per_class.AddressContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressContactRepository extends JpaRepository<AddressContact, Long> {
    
    List<AddressContact> findByCountry(String country);
    
    List<AddressContact> findByCity(String city);
    
    List<AddressContact> findByAddressType(AddressContact.AddressType addressType);
}