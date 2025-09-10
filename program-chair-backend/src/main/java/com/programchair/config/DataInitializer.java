// DataInitializer.java
package com.programchair.config;

import com.programchair.entity.ProgramChair;
import com.programchair.entity.relationships.*;
import com.programchair.entity.inheritance.single_table.*;
import com.programchair.entity.inheritance.joined.*;
import com.programchair.entity.inheritance.table_per_class.*;
import com.programchair.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private ProgramChairService programChairService;
    
    @Autowired
    private InstitutionService institutionService;
    
    @Autowired
    private ResearchAreaService researchAreaService;
    
    @Autowired
    private CommitteeService committeeService;
    
    @Autowired
    private ConferenceService conferenceService;
    
    @Autowired
    private InheritanceService inheritanceService;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("🌱 Initializing sample data...");
        
        // Initialize sample data
        initializeInstitutions();
        initializeResearchAreas();
        initializeCommittees();
        initializeProgramChairs();
        initializeConferences();
        initializeInheritanceExamples();
        
        System.out.println("✅ Sample data initialization completed!");
        System.out.println("🌐 You can now test the APIs at: http://localhost:8080/api/");
        System.out.println("📊 Database schema info: http://localhost:8080/api/database-info/schema-info");
    }
    
    private void initializeInstitutions() {
        System.out.println("📚 Creating sample institutions...");
        
        Institution[] institutions = {
            new Institution("Massachusetts Institute of Technology", "MIT", 
                          Institution.InstitutionType.UNIVERSITY, "Cambridge", "USA"),
            new Institution("Stanford University", "STANFORD", 
                          Institution.InstitutionType.UNIVERSITY, "Stanford", "USA"),
            new Institution("Indian Institute of Technology Delhi", "IITD", 
                          Institution.InstitutionType.UNIVERSITY, "New Delhi", "India"),
            new Institution("Google Research", "GOOGLE", 
                          Institution.InstitutionType.PRIVATE_COMPANY, "Mountain View", "USA"),
            new Institution("Microsoft Research", "MSR", 
                          Institution.InstitutionType.PRIVATE_COMPANY, "Redmond", "USA")
        };
        
        for (Institution institution : institutions) {
            institution.setEstablishedYear(2000 - (int)(Math.random() * 50));
            institution.setWebsiteUrl("https://" + institution.getName().toLowerCase().replace(" ", "") + ".edu");
            institution.setAccreditation("Grade A");
            institutionService.saveInstitution(institution);
        }
    }
    
    private void initializeResearchAreas() {
        System.out.println("🔬 Creating sample research areas...");
        
        ResearchArea[] areas = {
            new ResearchArea("Artificial Intelligence", "AI", "Study of intelligent agents and machine learning"),
            new ResearchArea("Machine Learning", "ML", "Algorithms that improve through experience"),
            new ResearchArea("Computer Vision", "CV", "Teaching computers to interpret visual information"),
            new ResearchArea("Natural Language Processing", "NLP", "Processing and analyzing natural language data"),
            new ResearchArea("Database Systems", "DB", "Storage, retrieval, and management of data"),
            new ResearchArea("Software Engineering", "SE", "Systematic approach to software development"),
            new ResearchArea("Cybersecurity", "SEC", "Protection of digital systems and data"),
            new ResearchArea("Human-Computer Interaction", "HCI", "Design and use of computer technology")
        };
        
        for (ResearchArea area : areas) {
            area.setKeywords(area.getName().toLowerCase() + ", computing, technology");
            area.setParentArea("Computer Science");
            researchAreaService.saveResearchArea(area);
        }
    }
    
    private void initializeCommittees() {
        System.out.println("🏛️ Creating sample committees...");
        
        Committee[] committees = {
            new Committee("Technical Program Committee", "TPC", 
                         "Reviews and selects papers for conferences", Committee.CommitteeType.TECHNICAL),
            new Committee("Organizing Committee", "OC", 
                         "Handles conference organization and logistics", Committee.CommitteeType.ORGANIZING),
            new Committee("Editorial Board", "EB", 
                         "Oversees journal publications and reviews", Committee.CommitteeType.EDITORIAL),
            new Committee("Advisory Committee", "AC", 
                         "Provides strategic guidance and direction", Committee.CommitteeType.ADVISORY),
            new Committee("Steering Committee", "SC", 
                         "Long-term planning and governance", Committee.CommitteeType.STEERING)
        };
        
        for (Committee committee : committees) {
            committee.setFormationDate(LocalDate.now().minusMonths((long)(Math.random() * 24)));
            committee.setMeetingFrequency("Monthly");
            committeeService.saveCommittee(committee);
        }
    }
    
    private void initializeProgramChairs() {
        System.out.println("👥 Creating sample program chairs...");
        
        // Get saved institutions and research areas
        var institutions = institutionService.getAllInstitutions();
        var researchAreas = researchAreaService.getAllResearchAreas();
        var committees = committeeService.getAllCommittees();
        
        ProgramChair[] chairs = {
            new ProgramChair("PC001", "john.smith@mit.edu", "Dr. John Smith", 
                           "+1-617-555-0101", "MIT Computer Science", 15, "Artificial Intelligence", 
                           "Leading expert in AI and machine learning with 15+ years of experience."),
            new ProgramChair("PC002", "alice.johnson@stanford.edu", "Prof. Alice Johnson", 
                           "+1-650-555-0102", "Stanford AI Lab", 12, "Machine Learning", 
                           "Renowned researcher in deep learning and neural networks."),
            new ProgramChair("PC003", "raj.patel@iitd.ac.in", "Dr. Raj Patel", 
                           "+91-11-555-0103", "IIT Delhi CSE", 10, "Computer Vision", 
                           "Expert in computer vision and image processing applications."),
            new ProgramChair("PC004", "maria.garcia@google.com", "Dr. Maria Garcia", 
                           "+1-650-555-0104", "Google Research", 8, "Natural Language Processing", 
                           "Research scientist specializing in NLP and computational linguistics."),
            new ProgramChair("PC005", "david.chen@microsoft.com", "Prof. David Chen", 
                           "+1-425-555-0105", "Microsoft Research", 20, "Database Systems", 
                           "Veteran researcher in distributed databases and cloud computing.")
        };
        
        for (int i = 0; i < chairs.length; i++) {
            // Save the program chair
            ProgramChair savedChair = programChairService.saveProgramChair(chairs[i]);
            
            // Create chair profile (ONE-TO-ONE)
            ChairProfile profile = new ChairProfile();
            profile.setProfilePictureUrl("https://example.com/profiles/" + savedChair.getChairId() + ".jpg");
            profile.setSocialLinkedin("linkedin.com/in/" + savedChair.getName().toLowerCase().replace(" ", ""));
            profile.setSocialTwitter("@" + savedChair.getName().replace(" ", "").toLowerCase());
            profile.setDateOfBirth(LocalDate.of(1970 + i * 2, 1 + i, 15 + i));
            profile.setNationality(i < 3 ? "American" : (i == 2 ? "Indian" : "Spanish"));
            profile.setPublicationsCount(50 + i * 20);
            profile.setAwardsReceived("Best Paper Award, Outstanding Researcher Award");
            
            programChairService.createProgramChairWithProfile(savedChair, profile);
            
            // Assign to institution (MANY-TO-ONE)
            if (i < institutions.size()) {
                programChairService.assignChairToInstitution(savedChair.getId(), institutions.get(i).getId());
            }
            
            // Add research areas (MANY-TO-MANY)
            for (int j = 0; j < Math.min(3, researchAreas.size()); j++) {
                int areaIndex = (i + j) % researchAreas.size();
                programChairService.addResearchAreaToChair(savedChair.getId(), researchAreas.get(areaIndex).getId());
            }
            
            // Add to committees (MANY-TO-MANY)
            for (int j = 0; j < Math.min(2, committees.size()); j++) {
                int committeeIndex = (i + j) % committees.size();
                programChairService.addChairToCommittee(savedChair.getId(), committees.get(committeeIndex).getId());
            }
        }
    }
    
    private void initializeConferences() {
        System.out.println("🎤 Creating sample conferences...");
        
        var programChairs = programChairService.getAllProgramChairs();
        
        Conference[] conferences = {
            new Conference("International Conference on Machine Learning", "ICML2024", 
                         LocalDate.of(2024, 7, 21), LocalDate.of(2024, 7, 27), "Vienna, Austria"),
            new Conference("Conference on Neural Information Processing Systems", "NEURIPS2024", 
                         LocalDate.of(2024, 12, 10), LocalDate.of(2024, 12, 16), "Vancouver, Canada"),
            new Conference("ACM SIGMOD International Conference", "SIGMOD2024", 
                         LocalDate.of(2024, 6, 9), LocalDate.of(2024, 6, 14), "Santiago, Chile"),
            new Conference("IEEE Conference on Computer Vision", "CVPR2024", 
                         LocalDate.of(2024, 6, 17), LocalDate.of(2024, 6, 21), "Seattle, USA"),
            new Conference("International Conference on Software Engineering", "ICSE2024", 
                         LocalDate.of(2024, 4, 14), LocalDate.of(2024, 4, 20), "Lisbon, Portugal")
        };
        
        for (int i = 0; i < conferences.length && i < programChairs.size(); i++) {
            Conference conference = conferences[i];
            conference.setDescription("Premier conference in " + conference.getName().substring(0, 20) + "...");
            conference.setMaxParticipants(1000 + i * 200);
            conference.setRegistrationFee(500.0 + i * 100);
            conference.setStatus(Conference.ConferenceStatus.PLANNED);
            
            // Assign to program chair (ONE-TO-MANY)
            programChairService.addConferenceToChair(programChairs.get(i).getId(), conference);
        }
    }
    
    private void initializeInheritanceExamples() {
        System.out.println("🏗️ Creating inheritance pattern examples...");
        
        // SINGLE TABLE INHERITANCE examples
        Author author1 = new Author("Dr. James Wilson", "james.wilson@university.edu", "+1-555-0201", 
                                   "Experienced researcher in AI", "Artificial Intelligence, Robotics", 45);
        Author author2 = new Author("Prof. Sarah Lee", "sarah.lee@college.edu", "+1-555-0202", 
                                   "Expert in machine learning", "Machine Learning, Data Mining", 38);
        
        Reviewer reviewer1 = new Reviewer("Dr. Michael Brown", "michael.brown@review.org", "+1-555-0301", 
                                        "Machine Learning");
        reviewer1.setReviewsCompleted(125);
        reviewer1.setAverageRating(4.7);
        
        Reviewer reviewer2 = new Reviewer("Prof. Lisa Wang", "lisa.wang@peer.edu", "+1-555-0302", 
                                        "Computer Vision");
        reviewer2.setReviewsCompleted(89);
        reviewer2.setAverageRating(4.5);
        
        inheritanceService.saveAuthor(author1);
        inheritanceService.saveAuthor(author2);
        inheritanceService.saveReviewer(reviewer1);
        inheritanceService.saveReviewer(reviewer2);
        
        // JOINED INHERITANCE examples
        Professor professor1 = new Professor("Dr. Robert Taylor", "robert.taylor@uni.edu", "Full Professor", 
                                           "Computer Science", "University of Technology", true, 
                                           "Data Structures, Algorithms", "Mon-Wed 2-4 PM", 250000.0, 4.8, 
                                           LocalDate.of(2010, 8, 15));
        
        Professor professor2 = new Professor("Prof. Jennifer Davis", "jennifer.davis@college.edu", "Associate Professor", 
                                           "Information Systems", "Tech College", false, 
                                           "Database Systems, Web Development", "Tue-Thu 3-5 PM", 150000.0, 4.6, 
                                           LocalDate.of(2015, 9, 1));
        
        Researcher researcher1 = new Researcher("Dr. Kevin Martinez", "kevin.martinez@lab.org", "Senior Researcher", 
                                               "AI Research", "Research Institute", "Deep Learning", 
                                               75, 1200, "Neural Architecture Search, Computer Vision", 
                                               "Vision Lab", 500000.0);
        
        Researcher researcher2 = new Researcher("Dr. Amanda Clark", "amanda.clark@research.com", "Principal Researcher", 
                                               "NLP Department", "Language Research Center", "Natural Language Processing", 
                                               60, 950, "Language Models, Text Generation", 
                                               "NLP Lab", 400000.0);
        
        inheritanceService.saveProfessor(professor1);
        inheritanceService.saveProfessor(professor2);
        inheritanceService.saveResearcher(researcher1);
        inheritanceService.saveResearcher(researcher2);
        
        // TABLE PER CONCRETE CLASS examples
        EmailContact email1 = new EmailContact("admin@techconf.org", true, "Primary Conference Email", 
                                             "Gmail", true);
        EmailContact email2 = new EmailContact("support@academicjournal.com", false, "Support Email", 
                                             "Outlook", true);
        
        PhoneContact phone1 = new PhoneContact("+1-555-0401", true, "Main Office", 
                                             "+1", PhoneContact.PhoneType.WORK, false);
        phone1.setBestTimeToCall("9 AM - 5 PM EST");
        
        PhoneContact phone2 = new PhoneContact("+91-11-2659-1234", false, "India Office", 
                                             "+91", PhoneContact.PhoneType.WORK, true);
        phone2.setBestTimeToCall("10 AM - 6 PM IST");
        
        AddressContact address1 = new AddressContact("123 Tech Street, Suite 456", false, "Office Address", 
                                                   "123 Tech Street", "San Francisco", "CA", 
                                                   "94105", "USA", AddressContact.AddressType.WORK);
        
        AddressContact address2 = new AddressContact("789 University Ave", true, "Campus Address", 
                                                   "789 University Ave", "Boston", "MA", 
                                                   "02139", "USA", AddressContact.AddressType.WORK);
        
        inheritanceService.saveEmailContact(email1);
        inheritanceService.saveEmailContact(email2);
        inheritanceService.savePhoneContact(phone1);
        inheritanceService.savePhoneContact(phone2);
        inheritanceService.saveAddressContact(address1);
        inheritanceService.saveAddressContact(address2);
    }
}