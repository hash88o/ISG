package com.programchair.repository;

import com.programchair.entity.inheritance.table_per_class.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    List<Contact> findByIsPrimary(Boolean isPrimary);
    
    List<Contact> findByIsVerified(Boolean isVerified);
    
    List<Contact> findByContactLabel(String contactLabel);
    
    @Query("SELECT c FROM Contact c WHERE TYPE(c) = :contactType")
    List<Contact> findByContactType(@Param("contactType") Class<? extends Contact> contactType);
}