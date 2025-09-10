package com.programchair.repository;

import com.programchair.entity.inheritance.table_per_class.EmailContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailContactRepository extends JpaRepository<EmailContact, Long> {
    
    List<EmailContact> findByEmailProvider(String emailProvider);
    
    List<EmailContact> findByIsBusinessEmail(Boolean isBusinessEmail);
    
    List<EmailContact> findByAutoForward(Boolean autoForward);
}