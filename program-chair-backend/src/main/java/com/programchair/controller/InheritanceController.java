package com.programchair.controller;

import com.programchair.entity.inheritance.single_table.*;
import com.programchair.entity.inheritance.joined.*;
import com.programchair.entity.inheritance.table_per_class.*;
import com.programchair.service.InheritanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/inheritance")
@CrossOrigin(origins = "http://localhost:4200")
public class InheritanceController {
    
    @Autowired
    private InheritanceService inheritanceService;
    
    // SINGLE TABLE INHERITANCE ENDPOINTS
    
    @GetMapping("/single-table/persons")
    public ResponseEntity<List<Person>> getAllPersons() {
        List<Person> persons = inheritanceService.getAllPersons();
        return ResponseEntity.ok(persons);
    }
    
    @GetMapping("/single-table/authors")
    public ResponseEntity<List<Author>> getAllAuthors() {
        List<Author> authors = inheritanceService.getAllAuthors();
        return ResponseEntity.ok(authors);
    }
    
    @GetMapping("/single-table/reviewers")
    public ResponseEntity<List<Reviewer>> getAllReviewers() {
        List<Reviewer> reviewers = inheritanceService.getAllReviewers();
        return ResponseEntity.ok(reviewers);
    }
    
    @GetMapping("/single-table/chair-persons")
    public ResponseEntity<List<ChairPerson>> getAllChairPersons() {
        List<ChairPerson> chairPersons = inheritanceService.getAllChairPersons();
        return ResponseEntity.ok(chairPersons);
    }
    
    @PostMapping("/single-table/authors")
    public ResponseEntity<Author> createAuthor(@Valid @RequestBody Author author) {
        Author savedAuthor = inheritanceService.saveAuthor(author);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAuthor);
    }
    
    @PostMapping("/single-table/reviewers")
    public ResponseEntity<Reviewer> createReviewer(@Valid @RequestBody Reviewer reviewer) {
        Reviewer savedReviewer = inheritanceService.saveReviewer(reviewer);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReviewer);
    }
    
    // JOINED INHERITANCE ENDPOINTS
    
    @GetMapping("/joined/academics")
    public ResponseEntity<List<Academic>> getAllAcademics() {
        List<Academic> academics = inheritanceService.getAllAcademics();
        return ResponseEntity.ok(academics);
    }
    
    @GetMapping("/joined/professors")
    public ResponseEntity<List<Professor>> getAllProfessors() {
        List<Professor> professors = inheritanceService.getAllProfessors();
        return ResponseEntity.ok(professors);
    }
    
    @GetMapping("/joined/researchers")
    public ResponseEntity<List<Researcher>> getAllResearchers() {
        List<Researcher> researchers = inheritanceService.getAllResearchers();
        return ResponseEntity.ok(researchers);
    }
    
    @PostMapping("/joined/professors")
    public ResponseEntity<Professor> createProfessor(@Valid @RequestBody Professor professor) {
        Professor savedProfessor = inheritanceService.saveProfessor(professor);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProfessor);
    }
    
    @PostMapping("/joined/researchers")
    public ResponseEntity<Researcher> createResearcher(@Valid @RequestBody Researcher researcher) {
        Researcher savedResearcher = inheritanceService.saveResearcher(researcher);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedResearcher);
    }
    
    // TABLE PER CONCRETE CLASS INHERITANCE ENDPOINTS
    
    @GetMapping("/table-per-class/contacts")
    public ResponseEntity<List<Contact>> getAllContacts() {
        List<Contact> contacts = inheritanceService.getAllContacts();
        return ResponseEntity.ok(contacts);
    }
    
    @GetMapping("/table-per-class/email-contacts")
    public ResponseEntity<List<EmailContact>> getAllEmailContacts() {
        List<EmailContact> emailContacts = inheritanceService.getAllEmailContacts();
        return ResponseEntity.ok(emailContacts);
    }
    
    @GetMapping("/table-per-class/phone-contacts")
    public ResponseEntity<List<PhoneContact>> getAllPhoneContacts() {
        List<PhoneContact> phoneContacts = inheritanceService.getAllPhoneContacts();
        return ResponseEntity.ok(phoneContacts);
    }
    
    @GetMapping("/table-per-class/address-contacts")
    public ResponseEntity<List<AddressContact>> getAllAddressContacts() {
        List<AddressContact> addressContacts = inheritanceService.getAllAddressContacts();
        return ResponseEntity.ok(addressContacts);
    }
    
    @PostMapping("/table-per-class/email-contacts")
    public ResponseEntity<EmailContact> createEmailContact(@Valid @RequestBody EmailContact emailContact) {
        EmailContact savedContact = inheritanceService.saveEmailContact(emailContact);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedContact);
    }
    
    @PostMapping("/table-per-class/phone-contacts")
    public ResponseEntity<PhoneContact> createPhoneContact(@Valid @RequestBody PhoneContact phoneContact) {
        PhoneContact savedContact = inheritanceService.savePhoneContact(phoneContact);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedContact);
    }
    
    @PostMapping("/table-per-class/address-contacts")
    public ResponseEntity<AddressContact> createAddressContact(@Valid @RequestBody AddressContact addressContact) {
        AddressContact savedContact = inheritanceService.saveAddressContact(addressContact);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedContact);
    }
}