package com.example.demo.Model;

import java.time.LocalDateTime;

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
@Table(
    uniqueConstraints = @UniqueConstraint(columnNames = {"duty_id", "student_id_number"})
)
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer attendanceId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "duty_id", nullable = false)
    private Duty duty;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id_number", nullable = false)
    private Student student;

    private Boolean absent;
    private LocalDateTime markedAt;
    private Integer markedByClinicalInstructorLicenseNumber;

    public Attendance() {
    }

    public Integer getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(Integer attendanceId) {
        this.attendanceId = attendanceId;
    }

    public Duty getDuty() {
        return duty;
    }

    public void setDuty(Duty duty) {
        this.duty = duty;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Boolean getAbsent() {
        return absent;
    }

    public void setAbsent(Boolean absent) {
        this.absent = absent;
    }

    public LocalDateTime getMarkedAt() {
        return markedAt;
    }

    public void setMarkedAt(LocalDateTime markedAt) {
        this.markedAt = markedAt;
    }

    public Integer getMarkedByClinicalInstructorLicenseNumber() {
        return markedByClinicalInstructorLicenseNumber;
    }

    public void setMarkedByClinicalInstructorLicenseNumber(Integer markedByClinicalInstructorLicenseNumber) {
        this.markedByClinicalInstructorLicenseNumber = markedByClinicalInstructorLicenseNumber;
    }

    public String getStatusLabel() {
        return Boolean.TRUE.equals(absent) ? "ABSENT" : "PRESENT";
    }
}
