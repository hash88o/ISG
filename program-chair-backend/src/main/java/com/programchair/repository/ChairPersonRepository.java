package com.programchair.repository;

import com.programchair.entity.inheritance.single_table.ChairPerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChairPersonRepository extends JpaRepository<ChairPerson, Long> {
    
    List<ChairPerson> findByAffiliation(String affiliation);
    
    List<ChairPerson> findBySpecialization(String specialization);
    
    @Query("SELECT cp FROM ChairPerson cp WHERE cp.yearsOfExperience >= :minYears")
    List<ChairPerson> findByMinimumExperience(@Param("minYears") Integer minYears);
}