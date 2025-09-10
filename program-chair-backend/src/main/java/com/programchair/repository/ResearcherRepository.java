package com.programchair.repository;

import com.programchair.entity.inheritance.joined.Researcher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResearcherRepository extends JpaRepository<Researcher, Long> {
    
    List<Researcher> findByResearchFocus(String researchFocus);
    
    List<Researcher> findByLabName(String labName);
    
    @Query("SELECT r FROM Researcher r WHERE r.publicationsCount >= :minPublications")
    List<Researcher> findByMinimumPublications(@Param("minPublications") Integer minPublications);
    
    @Query("SELECT r FROM Researcher r WHERE r.citationsCount >= :minCitations")
    List<Researcher> findByMinimumCitations(@Param("minCitations") Integer minCitations);
}