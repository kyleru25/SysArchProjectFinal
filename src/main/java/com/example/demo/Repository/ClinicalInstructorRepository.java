package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.ClinicalInstructor;

public interface ClinicalInstructorRepository extends JpaRepository<ClinicalInstructor, Integer> {
    Optional<ClinicalInstructor> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmailAddress(String emailAddress);
}
