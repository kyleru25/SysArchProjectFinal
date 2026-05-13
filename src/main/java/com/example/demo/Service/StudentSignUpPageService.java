package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Cluster;
import com.example.demo.Model.Section;
import com.example.demo.Model.Student;
import com.example.demo.Repository.ClusterRepository;
import com.example.demo.Repository.SectionRepository;
import com.example.demo.Repository.StudentRepository;

@Service
public class StudentSignUpPageService {

    private final StudentRepository repo;
    private final SectionRepository sectionRepository;
    private final ClusterRepository clusterRepository;

    public StudentSignUpPageService(StudentRepository repo, SectionRepository sectionRepository, ClusterRepository clusterRepository) {
        this.repo = repo;
        this.sectionRepository = sectionRepository;
        this.clusterRepository = clusterRepository;
    }

    public List<Section> getAllSections() {
        return sectionRepository.findAll();
    }

    public List<Cluster> getAllClusters() {
        return clusterRepository.findAll();
    }

    public void studentSignUp(String username, String password,
                            String lastName, String firstName, String gender, String emailAddress,
                            Integer idNumber, Integer yearLevel, Boolean enrollmentStatus,
                            Integer sectionId, Integer clusterId) throws Exception {

        boolean usernameExists = repo.existsByUsername(username);
        boolean emailAddressExists = repo.existsByEmailAddress(emailAddress);
        
        if (usernameExists && emailAddressExists) {
            throw new Exception("Username and email are already taken.");
        }

        if (usernameExists) {
            throw new Exception("Username already taken.");
        }

        if (emailAddressExists) {
            throw new Exception("Email already taken.");
        }

        if (idNumber == null) {
            throw new Exception("Student ID number is required.");
        }

        if (repo.existsById(idNumber)) {
            throw new Exception("Student ID number already exists.");
        }

        Student newStudent = new Student(username, password, lastName, firstName, gender, emailAddress, idNumber, yearLevel, enrollmentStatus);

        if (sectionId != null) {
            Section section = sectionRepository.findById(sectionId)
                    .orElseThrow(() -> new Exception("Selected section was not found."));
            newStudent.setSection(section);
        }

        if (clusterId != null) {
            Cluster cluster = clusterRepository.findById(clusterId)
                    .orElseThrow(() -> new Exception("Selected cluster was not found."));
            if (newStudent.getSection() != null && cluster.getSection() != null
                    && !cluster.getSection().getSectionId().equals(newStudent.getSection().getSectionId())) {
                throw new Exception("Selected cluster does not belong to the selected section.");
            }
            newStudent.setCluster(cluster);
        }

        if (newStudent.getEnrollmentStatus() == null) {
            newStudent.setEnrollmentStatus(true);
        }

        repo.save(newStudent);
    }
}
