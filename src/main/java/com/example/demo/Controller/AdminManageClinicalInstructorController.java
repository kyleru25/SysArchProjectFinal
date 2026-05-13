package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.demo.Service.ClinicalInstructorInvitationService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminManageClinicalInstructorController {
    private final ClinicalInstructorInvitationService invitationService;

    public AdminManageClinicalInstructorController(ClinicalInstructorInvitationService invitationService) {
        this.invitationService = invitationService;
    }
    
    @GetMapping("/adminManageClinicalInstructor")
    public String adminManageClinicalInstructorPage(HttpSession session, Model model) {
        Object admin = session.getAttribute("loggedInAdmin");

        if (admin == null) {
            return "redirect:/";
        }

        String invitationBase = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/clinicalInstructorRegister")
                .toUriString();

        model.addAttribute("loggedInAdmin", admin);
        model.addAttribute("clinicalInstructors", invitationService.getAllInvitations(invitationBase));
        model.addAttribute("totalInstructors", invitationService.getAllInvitations(invitationBase).size());
        model.addAttribute("activeInstructors", invitationService.countActive());
        model.addAttribute("pendingInvitations", invitationService.countPending());
        model.addAttribute("expiredInvitations", invitationService.countExpired());
        return "AdminManageClinicalInstructorPage";
    }

    @PostMapping("/admin/ci-invitations/send")
    public String sendClinicalInstructorInvitation(@RequestParam String firstName,
                                                   @RequestParam String lastName,
                                                   @RequestParam String email,
                                                   @RequestParam(required = false) String department,
                                                   @RequestParam(required = false) String workingPlace,
                                                   HttpSession session,
                                                   RedirectAttributes redirectAttributes) {
        Object admin = session.getAttribute("loggedInAdmin");
        if (admin == null) {
            return "redirect:/";
        }

        String invitationBase = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/clinicalInstructorRegister")
                .toUriString();

        var invitation = invitationService.createAndSendInvitation(firstName, lastName, email, department, workingPlace, invitationBase);
        redirectAttributes.addFlashAttribute("generatedInvitationLink", invitation.getInvitationLink());
        redirectAttributes.addFlashAttribute("success", "Invitation link generated. It can only be used once and expires after 30 minutes.");
        return "redirect:/adminManageClinicalInstructor";
    }
}
