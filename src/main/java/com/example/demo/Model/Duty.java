package com.example.demo.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Duty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dutyId;
    
    private Integer dutyDaysCount;
    private String dutyDays;
    private LocalDate dutyDate;
    private String dutyPlace;
    private String dutyPlaceAddress;
    private String dutyAssignedSchedule;
    private String dutyTimeIn;
    private String dutyTimeOut;
    private String dutyType;
    private String dutyAssignedCI;
    private Integer clinicalInstructorLicenseNumber;
    private Integer assignedStudentCluster;
    private String assignedClusterSection;
    private Integer assignedYearLevel;
    private Integer numberOfStudents;
    private Boolean dutyAccomplished;
    
    public Duty () {}

    public Duty(Integer dutyId, Integer dutyDaysCount, String dutyDays, String dutyPlace, String dutyPlaceAddress, String dutyAssignedSchedule, String dutyTimeIn, String dutyTimeOut, String dutyType, String dutyAssignedCI,  Integer assignedStudentCluster, String assignedClusterSection, Integer numberOfStudents, Boolean dutyAccomplished) {
        this.dutyId = dutyId;
        this.dutyDaysCount = dutyDaysCount;
        this.dutyDays = dutyDays;
        this.dutyPlace = dutyPlace;
        this.dutyPlaceAddress = dutyPlaceAddress;
        this.dutyAssignedSchedule = dutyAssignedSchedule;
        this.dutyTimeIn = dutyTimeIn;
        this.dutyTimeOut = dutyTimeOut;
        this.dutyType = dutyType;
        this.dutyAssignedCI = dutyAssignedCI;
        this.assignedStudentCluster = assignedStudentCluster;
        this.assignedClusterSection = assignedClusterSection;
        this.numberOfStudents = numberOfStudents;
        this.dutyAccomplished = dutyAccomplished;
    }

    public void setDutyId(Integer dutyId) {
        this.dutyId = dutyId;
    }

    public void setDutyDaysCount(Integer dutyDaysCount) {
        this.dutyDaysCount = dutyDaysCount;
    }

    public void setDutyDays(String dutyDays) {
        this.dutyDays = dutyDays;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
    }

    public void setDutyPlace(String dutyPlace) {
        this.dutyPlace = dutyPlace;
    }

    public void setDutyPlaceAddress(String dutyPlaceAddress) {
        this.dutyPlaceAddress = dutyPlaceAddress;
    }

    public void setDutyAssignedSchedule(String dutyAssignedSchedule) {
        this.dutyAssignedSchedule = dutyAssignedSchedule;
    }

    public void setDutyTimeIn(String dutyTimeIn) {
        this.dutyTimeIn = dutyTimeIn;
    }

    public void setDutyTimeOut(String dutyTimeOut) {
        this.dutyTimeOut = dutyTimeOut;
    }

    public void setDutyType(String dutyType) {
        this.dutyType = dutyType;
    }

    public void setDutyAssignedCI(String dutyAssignedCI) {
        this.dutyAssignedCI = dutyAssignedCI;
    }

    public void setClinicalInstructorLicenseNumber(Integer clinicalInstructorLicenseNumber) {
        this.clinicalInstructorLicenseNumber = clinicalInstructorLicenseNumber;
    }

    public void setAssignedStudentCluster(Integer assignedStudentCluster) {
        this.assignedStudentCluster = assignedStudentCluster;
    }

    public void setAssignedClusterSection(String assignedClusterSection) {
        this.assignedClusterSection = assignedClusterSection;
    }

    public void setAssignedClusterSectiom(String assignedClusterSection) {
        this.assignedClusterSection = assignedClusterSection;
    }

    public void setAssignedYearLevel(Integer assignedYearLevel) {
        this.assignedYearLevel = assignedYearLevel;
    }

    public void setNumberOfStudents(Integer numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public void setNunberOfStudents(Integer numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public void setDutyAccomplished(Boolean dutyAccomplished) {
        this.dutyAccomplished = dutyAccomplished;
    }

    public Integer getDutyId() {
        return dutyId;
    }

    public Integer getDutyDaysCount() {
        return dutyDaysCount;
    }

    public String getDutyDays() {
        return dutyDays;
    }

    public LocalDate getDutyDate() {
        return dutyDate;
    }

    public String getDutyPlace() {
        return dutyPlace;
    }

    public String getDutyAssignedCI() {
        return dutyAssignedCI;
    }

    public Integer getClinicalInstructorLicenseNumber() {
        return clinicalInstructorLicenseNumber;
    }

    public String getDutyPlaceAddress() {
        return dutyPlaceAddress;
    }

    public String getDutyAssignedSchedule() {
        return dutyAssignedSchedule;
    }

    public String getDutyTimeIn() {
        return dutyTimeIn;
    }

    public String getDutyTimeOut() {
        return dutyTimeOut;
    }

    public String getDutyTineOut() {
        return dutyTimeOut;
    }

    public String getDutyType() {
        return dutyType;
    }

    public String getDutyTyoe() {
        return dutyType;
    }

    public Integer getAssignedStudentCluster() {
        return assignedStudentCluster;
    }

    public String getAssignedClusterSection() {
        return assignedClusterSection;
    }

    public Integer getAssignedYearLevel() {
        return assignedYearLevel;
    }

    public Integer getNumberOfStudents() {
        return numberOfStudents;
    }

    public Boolean getDutyAccomplished() {
        return dutyAccomplished;
    }
}
