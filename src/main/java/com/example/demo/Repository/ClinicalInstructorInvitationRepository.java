package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.ClinicalInstructorInvitation;

public interface ClinicalInstructorInvitationRepository extends JpaRepository<ClinicalInstructorInvitation, Long> {
    Optional<ClinicalInstructorInvitation> findByToken(String token);
    long countByUsedTrue();
    long countByUsedFalse();
}
