package com.programchair.repository;

import com.programchair.entity.ProgramChair;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgramChairRepository extends JpaRepository<ProgramChair, Long> {
    
    // Custom query methods
    Optional<ProgramChair> findByChairId(String chairId);
    
    Optional<ProgramChair> findByEmailId(String emailId);
    
    List<ProgramChair> findByAffiliation(String affiliation);
    
    List<ProgramChair> findByIsActive(Boolean isActive);
    
    List<ProgramChair> findBySpecialization(String specialization);
    
    // Custom JPQL queries
    @Query("SELECT pc FROM ProgramChair pc WHERE pc.yearsOfExperience >= :minYears")
    List<ProgramChair> findByMinimumExperience(@Param("minYears") Integer minYears);
    
    @Query("SELECT pc FROM ProgramChair pc WHERE pc.name LIKE %:name%")
    List<ProgramChair> findByNameContaining(@Param("name") String name);
    
    // Join queries
    @Query("SELECT pc FROM ProgramChair pc JOIN pc.researchAreas ra WHERE ra.name = :areaName")
    List<ProgramChair> findByResearchAreaName(@Param("areaName") String areaName);
    
    @Query("SELECT pc FROM ProgramChair pc WHERE pc.institution.name = :institutionName")
    List<ProgramChair> findByInstitutionName(@Param("institutionName") String institutionName);
    
    // Count queries
    @Query("SELECT COUNT(pc) FROM ProgramChair pc WHERE pc.isActive = true")
    Long countActiveChairs();
    
    @Query("SELECT COUNT(c) FROM ProgramChair pc JOIN pc.conferences c WHERE pc.id = :chairId")
    Long countConferencesByChair(@Param("chairId") Long chairId);
}