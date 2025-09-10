package com.programchair.service;

import com.programchair.entity.relationships.Committee;
import com.programchair.repository.CommitteeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CommitteeService {
    
    @Autowired
    private CommitteeRepository committeeRepository;
    
    public List<Committee> getAllCommittees() {
        return committeeRepository.findAll();
    }
    
    public Optional<Committee> getCommitteeById(Long id) {
        return committeeRepository.findById(id);
    }
    
    public Committee saveCommittee(Committee committee) {
        return committeeRepository.save(committee);
    }
    
    public void deleteCommittee(Long id) {
        committeeRepository.deleteById(id);
    }
    
    public List<Committee> getCommitteesByType(Committee.CommitteeType type) {
        return committeeRepository.findByCommitteeType(type);
    }
    
    public List<Committee> getActiveCommittees() {
        return committeeRepository.findByIsActive(true);
    }
}