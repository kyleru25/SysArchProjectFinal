package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Model.Student;
import com.example.demo.Service.StudentSignUpPageService;

@Controller
public class StudentSignUpPageController {

    private final StudentSignUpPageService service;

    public StudentSignUpPageController(StudentSignUpPageService service) {
        this.service = service;
    }
    
    @GetMapping("/studentSignUp")
    public String signUpPage(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("sections", service.getAllSections());
        model.addAttribute("clusters", service.getAllClusters());
        return "StudentSignUpPage";
    }

    @PostMapping("/studentSignUp")
    public String signUpPage(@ModelAttribute Student student,
                             @RequestParam(required = false) Integer sectionId,
                             @RequestParam(required = false) Integer clusterId,
                             Model model) {
        try {
            service.studentSignUp(
                student.getUsername(),
                student.getPassword(),
                student.getLastName(),
                student.getFirstName(),
                student.getGender(),
                student.getEmailAddress(),
                student.getIdNumber(),
                student.getYearLevel(),
                student.getEnrollmentStatus(),
                sectionId,
                clusterId
            );
            model.addAttribute("registrationType", "Student");
            return "RegistrationSuccessPage";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("sections", service.getAllSections());
            model.addAttribute("clusters", service.getAllClusters());
            return "StudentSignUpPage";
        }

    }
}
