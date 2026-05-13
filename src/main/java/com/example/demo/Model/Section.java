package com.example.demo.Model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"year_level", "section_name"}))
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sectionId;

    @Column(name = "year_level")
    private Integer yearLevel;

    @Column(name = "section_name")
    private String sectionName;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cluster> clusters = new ArrayList<>();
    
    public Section() {}

    public Section(Integer yearLevel, String sectionName) {
        this.yearLevel = yearLevel;
        this.sectionName = sectionName;
    }

    public void setSectionId(Integer sectionId) {
        this.sectionId = sectionId;
    }

    public void setYearLevel(Integer yearLevel) {
        this.yearLevel = yearLevel;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public void setClusters(List<Cluster> clusters) {
        this.clusters = clusters;
    }

    public Integer getSectionId() {
        return sectionId;
    }

    public Integer getYearLevel() {
        return yearLevel;
    }

    public String getSectionName() {
        return sectionName;
    }

    public List<Cluster> getClusters() {
        return clusters;
    }

    public String getDisplayName() {
        String year = yearLevel == null ? "" : yearLevel + " Year - ";
        return year + "Section " + sectionName;
    }
}
