package com.project.attendance.service;

import com.project.attendance.model.AttendanceRecord;
import com.project.attendance.storage.Database;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class AttendanceService {

    private Database db;

    public AttendanceService(Database db) {
        this.db = db;
    }

    public void markAttendance(String studentId, LocalDate date, boolean present) {
        db.saveAttendance(new AttendanceRecord(studentId, date, present));
        System.out.println("Attendance marked!");
    }

    public List<AttendanceRecord> getAttendanceForStudent(String studentId) {
        return db.getAllAttendance().stream()
                .filter(r -> r.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }
}

