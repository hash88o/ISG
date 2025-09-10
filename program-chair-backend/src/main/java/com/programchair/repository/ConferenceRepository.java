package com.programchair.repository;

import com.programchair.entity.relationships.Conference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConferenceRepository extends JpaRepository<Conference, Long> {
    
    Optional<Conference> findByConferenceCode(String conferenceCode);
    
    List<Conference> findByProgramChairId(Long programChairId);
    
    List<Conference> findByLocation(String location);
    
    List<Conference> findByStatus(Conference.ConferenceStatus status);
    
    @Query("SELECT c FROM Conference c WHERE c.startDate BETWEEN :startDate AND :endDate")
    List<Conference> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT c FROM Conference c WHERE c.startDate >= :date ORDER BY c.startDate")
    List<Conference> findUpcomingConferences(@Param("date") LocalDate date);
    
    @Query("SELECT c FROM Conference c WHERE c.programChair.name LIKE %:chairName%")
    List<Conference> findByProgramChairNameContaining(@Param("chairName") String chairName);
}