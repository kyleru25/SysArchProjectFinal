package com.example.demo.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Model.Attendance;
import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.Cluster;
import com.example.demo.Model.Duty;
import com.example.demo.Model.Section;
import com.example.demo.Model.Student;
import com.example.demo.Repository.AttendanceRepository;
import com.example.demo.Repository.ClinicalInstructorRepository;
import com.example.demo.Repository.ClusterRepository;
import com.example.demo.Repository.DutyRepository;
import com.example.demo.Repository.StudentRepository;

@Service
public class DutyAssignmentService {
    public static final int EXTENSION_DAYS_PER_ABSENCE = 2;

    private final DutyRepository dutyRepository;
    private final AttendanceRepository attendanceRepository;
    private final ClinicalInstructorRepository clinicalInstructorRepository;
    private final ClusterRepository clusterRepository;
    private final StudentRepository studentRepository;

    public DutyAssignmentService(DutyRepository dutyRepository,
                                 AttendanceRepository attendanceRepository,
                                 ClinicalInstructorRepository clinicalInstructorRepository,
                                 ClusterRepository clusterRepository,
                                 StudentRepository studentRepository) {
        this.dutyRepository = dutyRepository;
        this.attendanceRepository = attendanceRepository;
        this.clinicalInstructorRepository = clinicalInstructorRepository;
        this.clusterRepository = clusterRepository;
        this.studentRepository = studentRepository;
    }

    public List<ClinicalInstructor> getAvailableClinicalInstructors(String selectedDatesCsv) {
        List<LocalDate> selectedDates = parseDates(selectedDatesCsv);
        if (selectedDates.isEmpty()) {
            return clinicalInstructorRepository.findAll().stream()
                    .filter(ci -> ci.getActive() == null || Boolean.TRUE.equals(ci.getActive()))
                    .collect(Collectors.toList());
        }

        return clinicalInstructorRepository.findAll().stream()
                .filter(ci -> ci.getActive() == null || Boolean.TRUE.equals(ci.getActive()))
                .filter(ci -> selectedDates.stream()
                        .noneMatch(date -> dutyRepository.existsByDutyDateAndClinicalInstructorLicenseNumber(date, ci.getLicenseNumber())))
                .collect(Collectors.toList());
    }

    @Transactional
    public void assignDuty(String selectedDatesCsv,
                           String dutyShift,
                           String dutyPlace,
                           String dutyAddress,
                           String reportingTime,
                           String endTime,
                           Integer ciLicenseNumber,
                           Integer clusterId) throws Exception {
        List<LocalDate> selectedDates = parseDates(selectedDatesCsv);
        if (selectedDates.isEmpty()) {
            throw new Exception("Please select at least one duty date.");
        }

        ClinicalInstructor ci = clinicalInstructorRepository.findById(ciLicenseNumber)
                .orElseThrow(() -> new Exception("Selected clinical instructor was not found."));

        Cluster cluster = clusterRepository.findById(clusterId)
                .orElseThrow(() -> new Exception("Selected cluster was not found."));

        Section section = cluster.getSection();
        if (section == null) {
            throw new Exception("Selected cluster has no section connection yet.");
        }

        for (LocalDate date : selectedDates) {
            if (dutyRepository.existsByDutyDateAndClinicalInstructorLicenseNumber(date, ciLicenseNumber)) {
                throw new Exception("The selected CI is already assigned on " + date + ". Choose another available CI.");
            }

            if (dutyRepository.existsByDutyDateAndAssignedYearLevelAndAssignedClusterSectionIgnoreCaseAndAssignedStudentCluster(
                    date, section.getYearLevel(), section.getSectionName(), cluster.getClusterNumber())) {
                throw new Exception("This cluster already has a duty assignment on " + date + ".");
            }
        }

        long studentsInCluster = studentRepository.countByCluster_ClusterIdNumber(cluster.getClusterIdNumber());
        int dayCount = selectedDates.size();

        for (LocalDate date : selectedDates) {
            Duty duty = new Duty();
            duty.setDutyDate(date);
            duty.setDutyDays(date.toString());
            duty.setDutyAssignedSchedule(date.toString());
            duty.setDutyDaysCount(dayCount);
            duty.setDutyPlace(dutyPlace);
            duty.setDutyPlaceAddress(dutyAddress);
            duty.setDutyTimeIn(reportingTime);
            duty.setDutyTimeOut(endTime);
            duty.setDutyType(dutyShift);
            duty.setDutyAssignedCI(ci.getFullName().trim());
            duty.setClinicalInstructorLicenseNumber(ci.getLicenseNumber());
            duty.setAssignedYearLevel(section.getYearLevel());
            duty.setAssignedClusterSection(section.getSectionName());
            duty.setAssignedStudentCluster(cluster.getClusterNumber());
            duty.setNumberOfStudents((int) studentsInCluster);
            duty.setDutyAccomplished(false);
            dutyRepository.save(duty);
        }
    }

    public List<StudentDutyScheduleView> getStudentDutySchedules(Student student) {
        if (student == null || student.getSection() == null || student.getCluster() == null) {
            return new ArrayList<>();
        }

        List<Duty> duties = dutyRepository.findByAssignedYearLevelAndAssignedClusterSectionIgnoreCaseAndAssignedStudentClusterOrderByDutyDateAsc(
                student.getSection().getYearLevel(),
                student.getSection().getSectionName(),
                student.getCluster().getClusterNumber());

        return duties.stream()
                .map(duty -> {
                    String status = attendanceRepository
                            .findByDuty_DutyIdAndStudent_IdNumber(duty.getDutyId(), student.getIdNumber())
                            .map(attendance -> Boolean.TRUE.equals(attendance.getAbsent()) ? "ABSENT" : "PRESENT")
                            .orElse(Boolean.TRUE.equals(duty.getDutyAccomplished()) ? "COMPLETED" : "ASSIGNED");

                    return new StudentDutyScheduleView(
                            duty.getDutyDate() != null ? duty.getDutyDate().toString() : duty.getDutyDays(),
                            duty.getDutyPlace(),
                            duty.getDutyPlaceAddress(),
                            duty.getDutyType(),
                            duty.getDutyTimeIn(),
                            duty.getDutyTimeOut(),
                            duty.getDutyAssignedCI(),
                            status);
                })
                .collect(Collectors.toList());
    }

    public List<ClinicalInstructorDutyScheduleView> getClinicalInstructorDutySchedules(ClinicalInstructor ci) {
        if (ci == null || ci.getLicenseNumber() == null) {
            return new ArrayList<>();
        }

        List<Duty> duties = dutyRepository.findByClinicalInstructorLicenseNumberOrderByDutyDateAsc(ci.getLicenseNumber());

        return duties.stream()
                .map(duty -> new ClinicalInstructorDutyScheduleView(
                        duty.getDutyId(),
                        duty.getDutyDate() != null ? duty.getDutyDate().toString() : duty.getDutyDays(),
                        duty.getDutyPlace(),
                        duty.getDutyPlaceAddress(),
                        duty.getDutyType(),
                        duty.getDutyTimeIn(),
                        duty.getDutyTimeOut(),
                        duty.getAssignedClusterSection(),
                        duty.getAssignedYearLevel(),
                        duty.getAssignedStudentCluster(),
                        duty.getNumberOfStudents(),
                        Boolean.TRUE.equals(duty.getDutyAccomplished()) ? "COMPLETED" : "ASSIGNED"))
                .collect(Collectors.toList());
    }

    public List<ClinicalInstructorAttendanceDutyView> getClinicalInstructorAttendanceSheets(ClinicalInstructor ci) {
        if (ci == null || ci.getLicenseNumber() == null) {
            return new ArrayList<>();
        }

        List<Duty> duties = dutyRepository.findByClinicalInstructorLicenseNumberOrderByDutyDateAsc(ci.getLicenseNumber());

        return duties.stream()
                .map(duty -> new ClinicalInstructorAttendanceDutyView(
                        duty.getDutyId(),
                        duty.getDutyDate() != null ? duty.getDutyDate().toString() : duty.getDutyDays(),
                        duty.getDutyPlace(),
                        duty.getDutyPlaceAddress(),
                        duty.getDutyType(),
                        duty.getDutyTimeIn(),
                        duty.getDutyTimeOut(),
                        buildSectionClusterLabel(duty),
                        buildStudentAttendanceRows(duty)))
                .collect(Collectors.toList());
    }

    @Transactional
    public void markStudentAttendance(ClinicalInstructor ci,
                                      Integer dutyId,
                                      List<Integer> studentIds,
                                      List<Integer> absentStudentIds) throws Exception {
        if (ci == null || ci.getLicenseNumber() == null) {
            throw new Exception("Clinical instructor session was not found. Please log in again.");
        }

        Duty duty = dutyRepository.findById(dutyId)
                .orElseThrow(() -> new Exception("Duty assignment was not found."));

        if (!ci.getLicenseNumber().equals(duty.getClinicalInstructorLicenseNumber())) {
            throw new Exception("You can only mark attendance for duties assigned to your CI account.");
        }

        List<Student> allowedStudents = findStudentsUnderDuty(duty);
        Set<Integer> allowedStudentIds = allowedStudents.stream()
                .map(Student::getIdNumber)
                .collect(Collectors.toSet());

        Set<Integer> absentIds = absentStudentIds == null
                ? Collections.emptySet()
                : new HashSet<>(absentStudentIds);

        if (studentIds == null || studentIds.isEmpty()) {
            throw new Exception("There are no students connected to this duty cluster yet.");
        }

        for (Integer studentId : studentIds) {
            if (!allowedStudentIds.contains(studentId)) {
                throw new Exception("Student ID " + studentId + " does not belong to this assigned section and cluster.");
            }

            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new Exception("Student ID " + studentId + " was not found."));

            Attendance attendance = attendanceRepository
                    .findByDuty_DutyIdAndStudent_IdNumber(duty.getDutyId(), student.getIdNumber())
                    .orElseGet(Attendance::new);

            attendance.setDuty(duty);
            attendance.setStudent(student);
            attendance.setAbsent(absentIds.contains(studentId));
            attendance.setMarkedAt(LocalDateTime.now());
            attendance.setMarkedByClinicalInstructorLicenseNumber(ci.getLicenseNumber());
            attendanceRepository.save(attendance);
        }

        duty.setDutyAccomplished(true);
        dutyRepository.save(duty);
    }

    public int countStudentAbsences(Student student) {
        if (student == null || student.getIdNumber() == null) {
            return 0;
        }
        return (int) attendanceRepository.countAbsencesByStudentId(student.getIdNumber());
    }

    public int countStudentDutyExtensions(Student student) {
        return countStudentAbsences(student) * EXTENSION_DAYS_PER_ABSENCE;
    }

    public int countStudentPresentDuties(Student student) {
        if (student == null || student.getIdNumber() == null) {
            return 0;
        }
        return (int) attendanceRepository.countPresentByStudentId(student.getIdNumber());
    }

    private List<StudentAttendanceView> buildStudentAttendanceRows(Duty duty) {
        List<Student> students = findStudentsUnderDuty(duty);
        Map<Integer, Attendance> attendanceMap = new HashMap<>();

        for (Attendance attendance : attendanceRepository.findByDuty_DutyId(duty.getDutyId())) {
            if (attendance.getStudent() != null && attendance.getStudent().getIdNumber() != null) {
                attendanceMap.put(attendance.getStudent().getIdNumber(), attendance);
            }
        }

        return students.stream()
                .sorted(Comparator
                        .comparing((Student student) -> safeString(student.getLastName()))
                        .thenComparing(student -> safeString(student.getFirstName()))
                        .thenComparing(Student::getIdNumber))
                .map(student -> {
                    Attendance attendance = attendanceMap.get(student.getIdNumber());
                    String fullName = (safeString(student.getLastName()) + ", " + safeString(student.getFirstName())).trim();
                    if (fullName.equals(",")) {
                        fullName = "Student " + student.getIdNumber();
                    }
                    return new StudentAttendanceView(
                            student.getIdNumber(),
                            fullName,
                            attendance != null && Boolean.TRUE.equals(attendance.getAbsent()),
                            attendance != null);
                })
                .collect(Collectors.toList());
    }

    private List<Student> findStudentsUnderDuty(Duty duty) {
        if (duty == null || duty.getAssignedYearLevel() == null || duty.getAssignedClusterSection() == null || duty.getAssignedStudentCluster() == null) {
            return new ArrayList<>();
        }

        return studentRepository.findBySection_YearLevelAndSection_SectionNameIgnoreCaseAndCluster_ClusterNumber(
                duty.getAssignedYearLevel(),
                duty.getAssignedClusterSection(),
                duty.getAssignedStudentCluster());
    }

    private String buildSectionClusterLabel(Duty duty) {
        String year = duty.getAssignedYearLevel() == null ? "" : duty.getAssignedYearLevel() + " Year - ";
        String section = duty.getAssignedClusterSection() == null || duty.getAssignedClusterSection().isBlank()
                ? "No section"
                : "Section " + duty.getAssignedClusterSection();
        String cluster = duty.getAssignedStudentCluster() == null
                ? "No cluster"
                : "Cluster " + duty.getAssignedStudentCluster();
        return year + section + " / " + cluster;
    }

    private String safeString(String value) {
        return value == null ? "" : value.trim();
    }

    private List<LocalDate> parseDates(String selectedDatesCsv) {
        if (selectedDatesCsv == null || selectedDatesCsv.isBlank()) {
            return new ArrayList<>();
        }

        return Arrays.stream(selectedDatesCsv.split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .map(LocalDate::parse)
                .collect(Collectors.toList());
    }
}
