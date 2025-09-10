package com.programchair.repository;

import com.programchair.entity.relationships.Committee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CommitteeRepository extends JpaRepository<Committee, Long> {
    
    Optional<Committee> findByCommitteeCode(String committeeCode);
    
    List<Committee> findByName(String name);
    
    List<Committee> findByCommitteeType(Committee.CommitteeType committeeType);
    
    List<Committee> findByIsActive(Boolean isActive);
    
    @Query("SELECT c FROM Committee c WHERE c.formationDate BETWEEN :startDate AND :endDate")
    List<Committee> findByFormationDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT c FROM Committee c WHERE SIZE(c.programChairs) >= :minChairs")
    List<Committee> findByMinimumProgramChairs(@Param("minChairs") Integer minChairs);
    
    @Query("SELECT COUNT(pc) FROM Committee c JOIN c.programChairs pc WHERE c.id = :committeeId")
    Long countProgramChairsByCommittee(@Param("committeeId") Long committeeId);
}