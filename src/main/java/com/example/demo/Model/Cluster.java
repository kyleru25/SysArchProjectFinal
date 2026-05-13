package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"section_id", "cluster_number"}))
public class Cluster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer clusterIdNumber;

    @Column(name = "cluster_number")
    private Integer clusterNumber;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "section_id")
    private Section section;

    public Cluster() {}

    public Cluster(Integer clusterIdNumber, Integer clusterNumber, Section section) {
        this.clusterIdNumber = clusterIdNumber;
        this.clusterNumber = clusterNumber;
        this.section = section;
    }

    public Cluster(Integer clusterNumber, Section section) {
        this.clusterNumber = clusterNumber;
        this.section = section;
    }

    public void setClusterIdNumber(Integer clusterIdNumber) {
        this.clusterIdNumber = clusterIdNumber;
    }

    public void setClusterNumber(Integer clusterNumber) {
        this.clusterNumber = clusterNumber;
    }

    public void setSection(Section section) {
        this.section = section;
    }

    public Integer getClusterIdNumber() {
        return clusterIdNumber;
    }

    public Integer getClusterNumber() {
        return clusterNumber;
    }

    public Section getSection() {
        return section;
    }

    public String getDisplayName() {
        if (section == null) {
            return "Cluster " + clusterNumber;
        }
        return section.getDisplayName() + " - Cluster " + clusterNumber;
    }
}
