package com.programchair.repository;

import com.programchair.entity.inheritance.single_table.Reviewer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewerRepository extends JpaRepository<Reviewer, Long> {
    
    List<Reviewer> findByExpertiseArea(String expertiseArea);
    
    List<Reviewer> findByIsActive(Boolean isActive);
    
    @Query("SELECT r FROM Reviewer r WHERE r.reviewsCompleted >= :minReviews")
    List<Reviewer> findByMinimumReviews(@Param("minReviews") Integer minReviews);
    
    @Query("SELECT r FROM Reviewer r WHERE r.averageRating >= :minRating")
    List<Reviewer> findByMinimumRating(@Param("minRating") Double minRating);
}