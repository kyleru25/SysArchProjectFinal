package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    Optional<Attendance> findByDuty_DutyIdAndStudent_IdNumber(Integer dutyId, Integer studentId);
    List<Attendance> findByDuty_DutyId(Integer dutyId);

    @Query("select count(a) from Attendance a where a.student.idNumber = :studentId and a.absent = true")
    long countAbsencesByStudentId(@Param("studentId") Integer studentId);

    @Query("select count(a) from Attendance a where a.student.idNumber = :studentId and (a.absent = false or a.absent is null)")
    long countPresentByStudentId(@Param("studentId") Integer studentId);
}
