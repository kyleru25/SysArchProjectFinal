package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Service.ClinicalInstructorRegistrationService;

@Controller
public class ClinicalInstructorRegistrationController {
    private final ClinicalInstructorRegistrationService registrationService;

    public ClinicalInstructorRegistrationController(ClinicalInstructorRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/clinicalInstructorRegister")
    public String clinicalInstructorRegisterPage(@RequestParam(required = false) String token, Model model) {
        try {
            model.addAttribute("clinicalInstructor", registrationService.buildPrefilledInstructor(token));
            model.addAttribute("token", token);
            return "ClinicalInstructorRegisterPage";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("clinicalInstructor", new ClinicalInstructor());
            return "ClinicalInstructorRegisterPage";
        }
    }

    @PostMapping("/clinicalInstructorRegister")
    public String registerClinicalInstructor(@RequestParam String token,
                                             @ModelAttribute ClinicalInstructor clinicalInstructor,
                                             Model model) {
        try {
            registrationService.registerWithToken(token, clinicalInstructor);
            model.addAttribute("registrationType", "Clinical instructor");
            return "RegistrationSuccessPage";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("token", token);
            model.addAttribute("clinicalInstructor", clinicalInstructor);
            return "ClinicalInstructorRegisterPage";
        }
    }
}
