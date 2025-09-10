package com.programchair.repository;

import com.programchair.entity.relationships.ResearchArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResearchAreaRepository extends JpaRepository<ResearchArea, Long> {
    
    Optional<ResearchArea> findByAreaCode(String areaCode);
    
    List<ResearchArea> findByName(String name);
    
    List<ResearchArea> findByParentArea(String parentArea);
    
    List<ResearchArea> findByIsActive(Boolean isActive);
    
    @Query("SELECT ra FROM ResearchArea ra WHERE ra.name LIKE %:keyword% OR ra.keywords LIKE %:keyword%")
    List<ResearchArea> findByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT ra FROM ResearchArea ra WHERE SIZE(ra.programChairs) >= :minChairs")
    List<ResearchArea> findByMinimumProgramChairs(@Param("minChairs") Integer minChairs);
    
    @Query("SELECT COUNT(pc) FROM ResearchArea ra JOIN ra.programChairs pc WHERE ra.id = :areaId")
    Long countProgramChairsByArea(@Param("areaId") Long areaId);
}