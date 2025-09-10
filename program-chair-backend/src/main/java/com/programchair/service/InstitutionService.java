package com.programchair.service;

import com.programchair.entity.relationships.Institution;
import com.programchair.repository.InstitutionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InstitutionService {
    
    @Autowired
    private InstitutionRepository institutionRepository;
    
    public List<Institution> getAllInstitutions() {
        return institutionRepository.findAll();
    }
    
    public Optional<Institution> getInstitutionById(Long id) {
        return institutionRepository.findById(id);
    }
    
    public Institution saveInstitution(Institution institution) {
        return institutionRepository.save(institution);
    }
    
    public void deleteInstitution(Long id) {
        institutionRepository.deleteById(id);
    }
    
    public List<Institution> getInstitutionsByType(Institution.InstitutionType type) {
        return institutionRepository.findByInstitutionType(type);
    }
    
    public List<Institution> getInstitutionsByCountry(String country) {
        return institutionRepository.findByCountry(country);
    }
}