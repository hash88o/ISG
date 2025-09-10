package com.programchair.service;

import com.programchair.entity.inheritance.single_table.*;
import com.programchair.entity.inheritance.joined.*;
import com.programchair.entity.inheritance.table_per_class.*;
import com.programchair.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class InheritanceService {
    
    // Single Table Inheritance repositories
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private ReviewerRepository reviewerRepository;
    @Autowired
    private ChairPersonRepository chairPersonRepository;
    
    // Joined Inheritance repositories
    @Autowired
    private AcademicRepository academicRepository;
    @Autowired
    private ProfessorRepository professorRepository;
    @Autowired
    private ResearcherRepository researcherRepository;
    
    // Table Per Concrete Class repositories
    @Autowired
    private ContactRepository contactRepository;
    @Autowired
    private EmailContactRepository emailContactRepository;
    @Autowired
    private PhoneContactRepository phoneContactRepository;
    @Autowired
    private AddressContactRepository addressContactRepository;
    
    // Single Table Inheritance operations
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
    
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
    
    public List<Reviewer> getAllReviewers() {
        return reviewerRepository.findAll();
    }
    
    public List<ChairPerson> getAllChairPersons() {
        return chairPersonRepository.findAll();
    }
    
    // Demonstrate polymorphic queries
    public List<Person> getPersonsByType(Class<? extends Person> personType) {
        return personRepository.findByPersonType(personType);
    }
    
    // Joined Inheritance operations
    public List<Academic> getAllAcademics() {
        return academicRepository.findAll();
    }
    
    public List<Professor> getAllProfessors() {
        return professorRepository.findAll();
    }
    
    public List<Researcher> getAllResearchers() {
        return researcherRepository.findAll();
    }
    
    // Table Per Concrete Class operations
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
    
    public List<EmailContact> getAllEmailContacts() {
        return emailContactRepository.findAll();
    }
    
    public List<PhoneContact> getAllPhoneContacts() {
        return phoneContactRepository.findAll();
    }
    
    public List<AddressContact> getAllAddressContacts() {
        return addressContactRepository.findAll();
    }
    
    // Save operations for inheritance examples
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }
    
    public Reviewer saveReviewer(Reviewer reviewer) {
        return reviewerRepository.save(reviewer);
    }
    
    public Professor saveProfessor(Professor professor) {
        return professorRepository.save(professor);
    }
    
    public Researcher saveResearcher(Researcher researcher) {
        return researcherRepository.save(researcher);
    }
    
    public EmailContact saveEmailContact(EmailContact emailContact) {
        return emailContactRepository.save(emailContact);
    }
    
    public PhoneContact savePhoneContact(PhoneContact phoneContact) {
        return phoneContactRepository.save(phoneContact);
    }
    
    public AddressContact saveAddressContact(AddressContact addressContact) {
        return addressContactRepository.save(addressContact);
    }
}