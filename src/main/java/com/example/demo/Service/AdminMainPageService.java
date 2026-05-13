package com.example.demo.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.Repository.ClinicalInstructorRepository;
import com.example.demo.Repository.ClusterRepository;
import com.example.demo.Repository.DutyPlaceRepository;
import com.example.demo.Repository.DutyRepository;
import com.example.demo.Repository.SectionRepository;
import com.example.demo.Model.Student;
import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.Cluster;
import com.example.demo.Model.DutyPlace;
import com.example.demo.Model.Section;

import java.util.List;

@Service
public class AdminMainPageService {
    
    private final StudentRepository studentRepository;
    private final ClinicalInstructorRepository ciRepository;
    private final DutyPlaceRepository dutyPlaceRepository;
    private final SectionRepository sectionRepository;
    private final ClusterRepository clusterRepository;
    private final DutyRepository dutyRepository;

    public AdminMainPageService(StudentRepository studentRepository,
                                ClinicalInstructorRepository ciRepository,
                                DutyPlaceRepository dutyPlaceRepository,
                                SectionRepository sectionRepository,
                                ClusterRepository clusterRepository,
                                DutyRepository dutyRepository) {
        this.studentRepository = studentRepository;
        this.ciRepository = ciRepository;
        this.dutyPlaceRepository = dutyPlaceRepository;
        this.sectionRepository = sectionRepository;
        this.clusterRepository = clusterRepository;
        this.dutyRepository = dutyRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<DutyPlace> getAllDutyPlaces() {
        return dutyPlaceRepository.findAll();
    }

    public List<ClinicalInstructor> getAlClinicalInstructors() {
        return ciRepository.findAll();
    }

    public List<Section> getAllSections() {
        return sectionRepository.findAll();
    }

    public List<Cluster> getAllClusters() {
        return clusterRepository.findAll();
    }

    public long getAssignedDutyCount() {
        return dutyRepository.count();
    }

    public void addDutyPlace(String dutyPlaceType, String dutyPlaceName, String dutyPlaceAddress) throws Exception {
        boolean dutyPlaceNameExists = dutyPlaceRepository.existsByDutyPlaceName(dutyPlaceName);
        boolean dutyPlaceAddressExists = dutyPlaceRepository.existsByDutyPlaceAddress(dutyPlaceAddress);

        if (dutyPlaceNameExists && dutyPlaceAddressExists) {
            throw new Exception("Duty Place already exists.");
        }

        DutyPlace newDutyPlace = new DutyPlace(dutyPlaceType, dutyPlaceName, dutyPlaceAddress);
        dutyPlaceRepository.save(newDutyPlace);
    }

    @Transactional
    public Section createSectionWithFourClusters(Integer yearLevel, String sectionName) throws Exception {
        if (yearLevel == null || sectionName == null || sectionName.isBlank()) {
            throw new Exception("Year level and section name are required.");
        }

        Section section = sectionRepository.findByYearLevelAndSectionNameIgnoreCase(yearLevel, sectionName.trim())
                .orElseGet(() -> sectionRepository.save(new Section(yearLevel, sectionName.trim().toUpperCase())));

        for (int i = 1; i <= 4; i++) {
            final int clusterNumber = i;
            clusterRepository.findBySection_SectionIdAndClusterNumber(section.getSectionId(), clusterNumber)
                    .orElseGet(() -> clusterRepository.save(new Cluster(clusterNumber, section)));
        }

        return section;
    }
}
