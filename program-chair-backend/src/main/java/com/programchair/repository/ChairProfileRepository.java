package com.programchair.repository;

import com.programchair.entity.relationships.ChairProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChairProfileRepository extends JpaRepository<ChairProfile, Long> {
    
    Optional<ChairProfile> findByProgramChairId(Long programChairId);
    
    List<ChairProfile> findByNationality(String nationality);
    
    @Query("SELECT cp FROM ChairProfile cp WHERE cp.publicationsCount >= :minPublications")
    List<ChairProfile> findByMinimumPublications(@Param("minPublications") Integer minPublications);
    
    @Query("SELECT cp FROM ChairProfile cp WHERE cp.socialLinkedin IS NOT NULL")
    List<ChairProfile> findProfilesWithLinkedIn();
}