package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    boolean existsByUsername(String username);
    boolean existsByEmailAddress(String emailAddress);
    Optional<Student> findByUsername(String username);
    long countByCluster_ClusterIdNumber(Integer clusterIdNumber);
    List<Student> findBySection_YearLevelAndSection_SectionNameIgnoreCaseAndCluster_ClusterNumber(Integer yearLevel, String sectionName, Integer clusterNumber);
}

