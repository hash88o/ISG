package com.programchair.service;

import com.programchair.entity.relationships.ResearchArea;
import com.programchair.repository.ResearchAreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ResearchAreaService {
    
    @Autowired
    private ResearchAreaRepository researchAreaRepository;
    
    public List<ResearchArea> getAllResearchAreas() {
        return researchAreaRepository.findAll();
    }
    
    public Optional<ResearchArea> getResearchAreaById(Long id) {
        return researchAreaRepository.findById(id);
    }
    
    public ResearchArea saveResearchArea(ResearchArea researchArea) {
        return researchAreaRepository.save(researchArea);
    }
    
    public void deleteResearchArea(Long id) {
        researchAreaRepository.deleteById(id);
    }
    
    public List<ResearchArea> getActiveResearchAreas() {
        return researchAreaRepository.findByIsActive(true);
    }
    
    public List<ResearchArea> searchByKeyword(String keyword) {
        return researchAreaRepository.findByKeyword(keyword);
    }
}