package com.project.attendance.model;

import java.time.LocalDate;

public class AttendanceRecord {
    private String studentId;
    private LocalDate date;
    private boolean present;

    public AttendanceRecord(String studentId, LocalDate date, boolean present) {
        this.studentId = studentId;
        this.date = date;
        this.present = present;
    }

    public String getStudentId() { return studentId; }
    public LocalDate getDate() { return date; }
    public boolean isPresent() { return present; }

    @Override
    public String toString() {
        return studentId + "," + date.toString() + "," + (present ? "1" : "0");
    }
}
