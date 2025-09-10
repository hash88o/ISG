package com.programchair.repository;

import com.programchair.entity.inheritance.joined.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    
    List<Professor> findByTenureStatus(Boolean tenureStatus);
    
    @Query("SELECT p FROM Professor p WHERE p.researchGrants >= :minGrants")
    List<Professor> findByMinimumGrants(@Param("minGrants") Double minGrants);
    
    @Query("SELECT p FROM Professor p WHERE p.studentEvaluations >= :minEvaluation")
    List<Professor> findByMinimumEvaluation(@Param("minEvaluation") Double minEvaluation);
}