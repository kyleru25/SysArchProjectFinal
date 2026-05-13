package com.example.demo.Service;

public class StudentDutyScheduleView {
    private String date;
    private String place;
    private String address;
    private String shift;
    private String reportingTime;
    private String endTime;
    private String clinicalInstructor;
    private String status;

    public StudentDutyScheduleView(String date, String place, String address, String shift, String reportingTime, String endTime, String clinicalInstructor, String status) {
        this.date = date;
        this.place = place;
        this.address = address;
        this.shift = shift;
        this.reportingTime = reportingTime;
        this.endTime = endTime;
        this.clinicalInstructor = clinicalInstructor;
        this.status = status;
    }

    public String getDate() { return date; }
    public String getPlace() { return place; }
    public String getAddress() { return address; }
    public String getShift() { return shift; }
    public String getReportingTime() { return reportingTime; }
    public String getEndTime() { return endTime; }
    public String getClinicalInstructor() { return clinicalInstructor; }
    public String getStatus() { return status; }
}
