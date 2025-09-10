package com.programchair.entity.inheritance.joined;

import com.programchair.entity.base.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "academics")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Academic extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column(name = "academic_rank")
    private String academicRank;
    
    @Column(name = "department")
    private String department;
    
    @Column(name = "institution")
    private String institution;
    
    // Constructors
    public Academic() {}
    
    public Academic(String name, String email, String academicRank, String department, String institution) {
        this.name = name;
        this.email = email;
        this.academicRank = academicRank;
        this.department = department;
        this.institution = institution;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAcademicRank() { return academicRank; }
    public void setAcademicRank(String academicRank) { this.academicRank = academicRank; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }
}
