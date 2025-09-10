package com.programchair.repository;

import com.programchair.entity.inheritance.joined.Academic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicRepository extends JpaRepository<Academic, Long> {
    
    Optional<Academic> findByEmail(String email);
    
    List<Academic> findByInstitution(String institution);
    
    List<Academic> findByDepartment(String department);
    
    List<Academic> findByAcademicRank(String academicRank);
    
    @Query("SELECT a FROM Academic a WHERE TYPE(a) = :academicType")
    List<Academic> findByAcademicType(@Param("academicType") Class<? extends Academic> academicType);
}