package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Student extends User{
    
    @Id
    private Integer idNumber;
    private Integer yearLevel;
    private Boolean enrollmentStatus;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "section_id")
    private Section section;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cluster_id")
    private Cluster cluster;

    public Student() {}

    public Student(String username, String password, String lastName, String firstName, String gender, String emailAddress, Integer idNumber, Integer yearLevel, Boolean enrollmentStatus) {
        super(username, password, lastName, firstName, gender, emailAddress);
        this.idNumber = idNumber;
        this.yearLevel = yearLevel;
        this.enrollmentStatus = enrollmentStatus;
    }

    public void setIdNumber(Integer idNumber) {
        this.idNumber = idNumber;
    }

    public void setYearLevel(Integer yearLevel) {
        this.yearLevel = yearLevel;
    }

    public void setEnrollmentStatus(Boolean enrollmentStatus) {
        this.enrollmentStatus = enrollmentStatus;
    }

    public void setSection(Section section) {
        this.section = section;
        if (section != null) {
            this.yearLevel = section.getYearLevel();
        }
    }

    public void setCluster(Cluster cluster) {
        this.cluster = cluster;
    }

    public Integer getIdNumber() {
        return idNumber;
    }

    public Integer getYearLevel() {
        return yearLevel;
    }

    public Boolean getEnrollmentStatus() {
        return enrollmentStatus;
    }

    public Section getSection() {
        return section;
    }

    public Cluster getCluster() {
        return cluster;
    }

    public String getSectionName() {
        return section != null ? section.getSectionName() : "Unassigned";
    }

    public Integer getClusterNumber() {
        return cluster != null ? cluster.getClusterNumber() : null;
    }
}
