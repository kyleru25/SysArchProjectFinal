package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.Model.ClinicalInstructorInvitation;
import com.example.demo.Repository.ClinicalInstructorInvitationRepository;

@Service
public class ClinicalInstructorInvitationService {
    private final ClinicalInstructorInvitationRepository invitationRepository;
    private final ObjectProvider<JavaMailSender> mailSenderProvider;

    @Value("${app.invitation.expiration-minutes:30}")
    private long expirationMinutes;

    @Value("${app.mail.enabled:false}")
    private boolean mailEnabled;

    @Value("${spring.mail.username:}")
    private String mailFrom;

    public ClinicalInstructorInvitationService(ClinicalInstructorInvitationRepository invitationRepository,
                                               ObjectProvider<JavaMailSender> mailSenderProvider) {
        this.invitationRepository = invitationRepository;
        this.mailSenderProvider = mailSenderProvider;
    }

    public ClinicalInstructorInvitation createAndSendInvitation(String firstName,
                                                               String lastName,
                                                               String email,
                                                               String department,
                                                               String workingPlace,
                                                               String invitationLinkBase) {
        ClinicalInstructorInvitation invitation = new ClinicalInstructorInvitation();
        invitation.setFirstName(firstName);
        invitation.setLastName(lastName);
        invitation.setEmail(email);
        invitation.setDepartment(department);
        invitation.setWorkingPlace(workingPlace);
        invitation.setToken(UUID.randomUUID().toString());
        invitation.setCreatedAt(LocalDateTime.now());
        invitation.setExpiresAt(LocalDateTime.now().plusMinutes(expirationMinutes));
        invitation.setUsed(false);

        invitation = invitationRepository.save(invitation);
        String link = invitationLinkBase + "?token=" + invitation.getToken();
        invitation.setInvitationLink(link);

        sendEmailIfConfigured(invitation, link);
        return invitation;
    }

    private void sendEmailIfConfigured(ClinicalInstructorInvitation invitation, String link) {
        if (!mailEnabled) {
            return;
        }

        JavaMailSender mailSender = mailSenderProvider.getIfAvailable();
        if (mailSender == null) {
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            if (mailFrom != null && !mailFrom.isBlank()) {
                message.setFrom(mailFrom);
            }
            message.setTo(invitation.getEmail());
            message.setSubject("SYSTEC Clinical Instructor Registration Link");
            message.setText("Hello " + invitation.getFirstName() + ",\n\n"
                    + "Please register your clinical instructor account using this one-time link:\n"
                    + link + "\n\n"
                    + "This link can only be used once and will expire in " + expirationMinutes + " minutes.\n\n"
                    + "SYSTEC Admin");
            mailSender.send(message);
        } catch (Exception ignored) {
            // The generated link is still shown to the admin even when SMTP is not configured.
        }
    }

    public List<ClinicalInstructorInvitation> getAllInvitations(String invitationLinkBase) {
        List<ClinicalInstructorInvitation> invitations = invitationRepository.findAll();
        for (ClinicalInstructorInvitation invitation : invitations) {
            invitation.setInvitationLink(invitationLinkBase + "?token=" + invitation.getToken());
        }
        return invitations;
    }

    public long countActive() {
        return invitationRepository.countByUsedTrue();
    }

    public long countPending() {
        return invitationRepository.findAll().stream().filter(inv -> "PENDING".equals(inv.getStatus())).count();
    }

    public long countExpired() {
        return invitationRepository.findAll().stream().filter(inv -> "EXPIRED".equals(inv.getStatus())).count();
    }
}
