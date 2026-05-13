package com.example.demo.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Duty;

public interface DutyRepository extends JpaRepository<Duty, Integer> {
    boolean existsByDutyDateAndClinicalInstructorLicenseNumber(LocalDate dutyDate, Integer clinicalInstructorLicenseNumber);
    boolean existsByDutyDateAndAssignedYearLevelAndAssignedClusterSectionIgnoreCaseAndAssignedStudentCluster(LocalDate dutyDate, Integer assignedYearLevel, String assignedClusterSection, Integer assignedStudentCluster);
    List<Duty> findByDutyDateIn(List<LocalDate> dates);
    List<Duty> findByClinicalInstructorLicenseNumberOrderByDutyDateAsc(Integer clinicalInstructorLicenseNumber);
    List<Duty> findByAssignedYearLevelAndAssignedClusterSectionIgnoreCaseAndAssignedStudentClusterOrderByDutyDateAsc(Integer assignedYearLevel, String assignedClusterSection, Integer assignedStudentCluster);
}
