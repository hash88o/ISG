package com.programchair.entity.inheritance.joined;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "professors")
public class Professor extends Academic {
    
    @Column(name = "tenure_status")
    private Boolean tenureStatus;
    
    @Column(name = "courses_taught")
    private String coursesTaught;
    
    @Column(name = "office_hours")
    private String officeHours;
    
    @Column(name = "research_grants")
    private Double researchGrants;
    
    @Column(name = "student_evaluations")
    private Double studentEvaluations;
    
    @Column(name = "hire_date")
    private LocalDate hireDate;
    
    // Constructors
    public Professor() {}
    
    public Professor(String name, String email, String academicRank, String department, String institution,
                    Boolean tenureStatus, String coursesTaught, String officeHours, Double researchGrants,
                    Double studentEvaluations, LocalDate hireDate) {
        super(name, email, academicRank, department, institution);
        this.tenureStatus = tenureStatus;
        this.coursesTaught = coursesTaught;
        this.officeHours = officeHours;
        this.researchGrants = researchGrants;
        this.studentEvaluations = studentEvaluations;
        this.hireDate = hireDate;
    }
    
    // Getters and Setters
    public Boolean getTenureStatus() { return tenureStatus; }
    public void setTenureStatus(Boolean tenureStatus) { this.tenureStatus = tenureStatus; }
    
    public String getCoursesTaught() { return coursesTaught; }
    public void setCoursesTaught(String coursesTaught) { this.coursesTaught = coursesTaught; }
    
    public String getOfficeHours() { return officeHours; }
    public void setOfficeHours(String officeHours) { this.officeHours = officeHours; }
    
    public Double getResearchGrants() { return researchGrants; }
    public void setResearchGrants(Double researchGrants) { this.researchGrants = researchGrants; }
    
    public Double getStudentEvaluations() { return studentEvaluations; }
    public void setStudentEvaluations(Double studentEvaluations) { this.studentEvaluations = studentEvaluations; }
    
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}