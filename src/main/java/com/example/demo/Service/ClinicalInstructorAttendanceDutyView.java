package com.example.demo.Service;

import java.util.List;

public class ClinicalInstructorAttendanceDutyView {
    private Integer dutyId;
    private String date;
    private String place;
    private String address;
    private String shift;
    private String reportingTime;
    private String endTime;
    private String sectionClusterLabel;
    private List<StudentAttendanceView> students;

    public ClinicalInstructorAttendanceDutyView(Integer dutyId,
                                                String date,
                                                String place,
                                                String address,
                                                String shift,
                                                String reportingTime,
                                                String endTime,
                                                String sectionClusterLabel,
                                                List<StudentAttendanceView> students) {
        this.dutyId = dutyId;
        this.date = date;
        this.place = place;
        this.address = address;
        this.shift = shift;
        this.reportingTime = reportingTime;
        this.endTime = endTime;
        this.sectionClusterLabel = sectionClusterLabel;
        this.students = students;
    }

    public Integer getDutyId() { return dutyId; }
    public String getDate() { return date; }
    public String getPlace() { return place; }
    public String getAddress() { return address; }
    public String getShift() { return shift; }
    public String getReportingTime() { return reportingTime; }
    public String getEndTime() { return endTime; }
    public String getSectionClusterLabel() { return sectionClusterLabel; }
    public List<StudentAttendanceView> getStudents() { return students; }
}
