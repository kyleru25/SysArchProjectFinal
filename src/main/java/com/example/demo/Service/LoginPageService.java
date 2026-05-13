package com.example.demo.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Admin;
import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.LoginResult;
import com.example.demo.Model.Student;
import com.example.demo.Repository.ClinicalInstructorRepository;
import com.example.demo.Repository.StudentRepository;

@Service
public class LoginPageService {

    private final StudentRepository studentRepository;
    private final ClinicalInstructorRepository clinicalInstructorRepository;

    public LoginPageService(StudentRepository studentRepository,
                            ClinicalInstructorRepository clinicalInstructorRepository) {
        this.studentRepository = studentRepository;
        this.clinicalInstructorRepository = clinicalInstructorRepository;
    }

    public LoginResult login(String username, String password) {

        if (username.equals("admin123") && password.equals("admin13")) {
            Admin admin = new Admin(
                "admin123",
                "admin13",
                "Administrator",
                "System",
                "Male",
                "admin@systec.com",
                1
            );
            return new LoginResult("ADMIN", admin);
        }

        Optional<Student> studentOpt = studentRepository.findByUsername(username);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            if (student.getPassword().equals(password)) {
                return new LoginResult("STUDENT", student);
            }
            throw new RuntimeException("Invalid password.");
        }

        // CI LOGIN
        Optional<ClinicalInstructor> ciOpt = clinicalInstructorRepository.findByUsername(username);
        if (ciOpt.isPresent()) {
            ClinicalInstructor ci = ciOpt.get();
            if (ci.getPassword().equals(password)) {
                return new LoginResult("CI", ci);
            }
            throw new RuntimeException("Invalid password.");
        }

        throw new RuntimeException("Username not found.");
    }
}