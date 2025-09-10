package com.programchair.service;

import com.programchair.entity.relationships.Conference;
import com.programchair.repository.ConferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ConferenceService {
    
    @Autowired
    private ConferenceRepository conferenceRepository;
    
    public List<Conference> getAllConferences() {
        return conferenceRepository.findAll();
    }
    
    public Optional<Conference> getConferenceById(Long id) {
        return conferenceRepository.findById(id);
    }
    
    public Conference saveConference(Conference conference) {
        return conferenceRepository.save(conference);
    }
    
    public void deleteConference(Long id) {
        conferenceRepository.deleteById(id);
    }
    
    public List<Conference> getUpcomingConferences() {
        return conferenceRepository.findUpcomingConferences(LocalDate.now());
    }
    
    public List<Conference> getConferencesByStatus(Conference.ConferenceStatus status) {
        return conferenceRepository.findByStatus(status);
    }
    
    public List<Conference> getConferencesByLocation(String location) {
        return conferenceRepository.findByLocation(location);
    }
}
