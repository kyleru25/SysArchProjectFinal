package com.example.demo.Service;

public class ClinicalInstructorDutyScheduleView {
    private Integer dutyId;
    private String date;
    private String place;
    private String address;
    private String shift;
    private String reportingTime;
    private String endTime;
    private String sectionName;
    private Integer yearLevel;
    private Integer clusterNumber;
    private Integer numberOfStudents;
    private String status;

    public ClinicalInstructorDutyScheduleView(Integer dutyId,
                                              String date,
                                              String place,
                                              String address,
                                              String shift,
                                              String reportingTime,
                                              String endTime,
                                              String sectionName,
                                              Integer yearLevel,
                                              Integer clusterNumber,
                                              Integer numberOfStudents,
                                              String status) {
        this.dutyId = dutyId;
        this.date = date;
        this.place = place;
        this.address = address;
        this.shift = shift;
        this.reportingTime = reportingTime;
        this.endTime = endTime;
        this.sectionName = sectionName;
        this.yearLevel = yearLevel;
        this.clusterNumber = clusterNumber;
        this.numberOfStudents = numberOfStudents;
        this.status = status;
    }

    public Integer getDutyId() { return dutyId; }
    public String getDate() { return date; }
    public String getPlace() { return place; }
    public String getAddress() { return address; }
    public String getShift() { return shift; }
    public String getReportingTime() { return reportingTime; }
    public String getEndTime() { return endTime; }
    public String getSectionName() { return sectionName; }
    public Integer getYearLevel() { return yearLevel; }
    public Integer getClusterNumber() { return clusterNumber; }
    public Integer getNumberOfStudents() { return numberOfStudents; }
    public String getStatus() { return status; }

    public String getSectionClusterLabel() {
        String year = yearLevel == null ? "" : yearLevel + " Year - ";
        String section = sectionName == null || sectionName.isBlank() ? "No section" : "Section " + sectionName;
        String cluster = clusterNumber == null ? "No cluster" : "Cluster " + clusterNumber;
        return year + section + " / " + cluster;
    }
}
