package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Section;

public interface SectionRepository extends JpaRepository<Section, Integer> {
    Optional<Section> findByYearLevelAndSectionNameIgnoreCase(Integer yearLevel, String sectionName);
}
