package com.programchair.repository;

import com.programchair.entity.relationships.Institution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InstitutionRepository extends JpaRepository<Institution, Long> {
    
    Optional<Institution> findByInstitutionCode(String institutionCode);
    
    List<Institution> findByName(String name);
    
    List<Institution> findByInstitutionType(Institution.InstitutionType institutionType);
    
    List<Institution> findByCountry(String country);
    
    List<Institution> findByCity(String city);
    
    @Query("SELECT i FROM Institution i WHERE i.establishedYear >= :year")
    List<Institution> findByMinimumEstablishedYear(@Param("year") Integer year);
    
    @Query("SELECT i FROM Institution i WHERE SIZE(i.programChairs) >= :minChairs")
    List<Institution> findByMinimumProgramChairs(@Param("minChairs") Integer minChairs);
    
    @Query("SELECT COUNT(pc) FROM Institution i JOIN i.programChairs pc WHERE i.id = :institutionId")
    Long countProgramChairsByInstitution(@Param("institutionId") Long institutionId);
}