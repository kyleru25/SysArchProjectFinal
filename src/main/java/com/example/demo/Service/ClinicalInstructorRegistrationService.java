package com.example.demo.Service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.ClinicalInstructorInvitation;
import com.example.demo.Repository.ClinicalInstructorInvitationRepository;
import com.example.demo.Repository.ClinicalInstructorRepository;

@Service
public class ClinicalInstructorRegistrationService {
    private final ClinicalInstructorInvitationRepository invitationRepository;
    private final ClinicalInstructorRepository clinicalInstructorRepository;

    public ClinicalInstructorRegistrationService(ClinicalInstructorInvitationRepository invitationRepository,
                                                 ClinicalInstructorRepository clinicalInstructorRepository) {
        this.invitationRepository = invitationRepository;
        this.clinicalInstructorRepository = clinicalInstructorRepository;
    }

    public ClinicalInstructorInvitation validateInvitation(String token) throws Exception {
        if (token == null || token.isBlank()) {
            throw new Exception("Missing registration token. Please ask the admin to send a new invitation link.");
        }

        ClinicalInstructorInvitation invitation = invitationRepository.findByToken(token)
                .orElseThrow(() -> new Exception("Invalid registration token."));

        if (Boolean.TRUE.equals(invitation.getUsed())) {
            throw new Exception("This invitation link was already used. Please ask the admin for a new link.");
        }

        if (invitation.getExpiresAt() != null && invitation.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new Exception("This invitation link already expired. Please ask the admin for a new link.");
        }

        return invitation;
    }

    public ClinicalInstructor buildPrefilledInstructor(String token) throws Exception {
        ClinicalInstructorInvitation invitation = validateInvitation(token);
        ClinicalInstructor instructor = new ClinicalInstructor();
        instructor.setFirstName(invitation.getFirstName());
        instructor.setLastName(invitation.getLastName());
        instructor.setEmailAddress(invitation.getEmail());
        instructor.setDepartment(invitation.getDepartment());
        instructor.setWorkingPlace(invitation.getWorkingPlace());
        instructor.setActive(true);
        return instructor;
    }

    @Transactional
    public void registerWithToken(String token, ClinicalInstructor instructor) throws Exception {
        ClinicalInstructorInvitation invitation = validateInvitation(token);

        if (clinicalInstructorRepository.existsByUsername(instructor.getUsername())) {
            throw new Exception("Username already taken.");
        }

        if (clinicalInstructorRepository.existsByEmailAddress(invitation.getEmail())) {
            throw new Exception("A clinical instructor account is already using this email.");
        }

        if (instructor.getLicenseNumber() == null) {
            throw new Exception("License number is required.");
        }

        if (clinicalInstructorRepository.existsById(instructor.getLicenseNumber())) {
            throw new Exception("License number already exists.");
        }

        instructor.setFirstName(invitation.getFirstName());
        instructor.setLastName(invitation.getLastName());
        instructor.setEmailAddress(invitation.getEmail());
        instructor.setDepartment(invitation.getDepartment());
        instructor.setWorkingPlace(invitation.getWorkingPlace());
        instructor.setActive(true);
        clinicalInstructorRepository.save(instructor);

        invitation.setUsed(true);
        invitation.setUsedAt(LocalDateTime.now());
        invitationRepository.save(invitation);
    }
}
