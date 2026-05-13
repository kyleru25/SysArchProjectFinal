package com.example.demo.Service;

public class StudentAttendanceView {
    private Integer studentId;
    private String studentName;
    private Boolean absent;
    private Boolean marked;

    public StudentAttendanceView(Integer studentId, String studentName, Boolean absent, Boolean marked) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.absent = absent;
        this.marked = marked;
    }

    public Integer getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public Boolean getAbsent() { return absent; }
    public Boolean getMarked() { return marked; }

    public String getStatusLabel() {
        if (!Boolean.TRUE.equals(marked)) {
            return "NOT MARKED";
        }
        return Boolean.TRUE.equals(absent) ? "ABSENT" : "PRESENT";
    }
}
