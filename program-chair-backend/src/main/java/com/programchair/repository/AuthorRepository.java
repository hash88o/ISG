package com.programchair.repository;

import com.programchair.entity.inheritance.single_table.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    List<Author> findByResearchInterests(String researchInterests);
    
    @Query("SELECT a FROM Author a WHERE a.hIndex >= :minHIndex")
    List<Author> findByMinimumHIndex(@Param("minHIndex") Integer minHIndex);
    
    @Query("SELECT a FROM Author a WHERE a.researchInterests LIKE %:interest%")
    List<Author> findByResearchInterestContaining(@Param("interest") String interest);
}