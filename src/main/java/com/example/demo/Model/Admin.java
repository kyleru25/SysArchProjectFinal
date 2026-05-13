package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Admin extends User{

    @Id
    private Integer adminIdNumber;
    
    public Admin (){};

    public Admin(String username, String password, String lastName, String firstName, String gender, String emailAddress, Integer adminIdNumber) {
        super(username, password, lastName, firstName, gender, emailAddress);
        this.adminIdNumber = adminIdNumber;
    }

    public void setAdminIdNumber(Integer adminIdNumber) {
        this.adminIdNumber = adminIdNumber;
    }

    public Integer getAdminIdNumber() {
        return adminIdNumber;
    }
}
