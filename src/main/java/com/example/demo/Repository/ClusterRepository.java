package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Cluster;

public interface ClusterRepository extends JpaRepository<Cluster, Integer> {
    List<Cluster> findBySection_SectionIdOrderByClusterNumberAsc(Integer sectionId);
    Optional<Cluster> findBySection_SectionIdAndClusterNumber(Integer sectionId, Integer clusterNumber);
}
