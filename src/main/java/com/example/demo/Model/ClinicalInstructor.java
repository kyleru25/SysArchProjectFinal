package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ClinicalInstructor extends User{

    @Id
    private Integer licenseNumber;
    private Integer age;
    private String department;
    private String workingPlace;
    private Boolean active;

    public ClinicalInstructor() {}

    public ClinicalInstructor(String username, String password, String lastName, String firstName, String gender, String emailAddress, Integer licenseNumber, Integer age) {
        super(username, password, lastName, firstName, gender, emailAddress);
        this.licenseNumber = licenseNumber;
        this.age = age;
        this.active = true;
    }

    public void setLicenseNumber(Integer licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setWorkingPlace(String workingPlace) {
        this.workingPlace = workingPlace;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getLicenseNumber() {
        return licenseNumber;
    }

    public Integer getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getWorkingPlace() {
        return workingPlace;
    }

    public Boolean getActive() {
        return active;
    }

    public String getFullName() {
        return (getFirstName() == null ? "" : getFirstName()) + " " + (getLastName() == null ? "" : getLastName());
    }
}
