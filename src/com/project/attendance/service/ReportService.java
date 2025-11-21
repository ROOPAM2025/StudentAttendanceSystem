package com.project.attendance.service;

import com.project.attendance.model.AttendanceRecord;
import com.project.attendance.storage.Database;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ReportService {

    private Database db;

    public ReportService(Database db) {
        this.db = db;
    }

    public void exportStudentReport(String studentId, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            bw.write("studentId,date,present");
            bw.newLine();

            for (AttendanceRecord r : db.getAllAttendance()) {
                if (r.getStudentId().equals(studentId)) {
                    bw.write(r.toString());
                    bw.newLine();
                }
            }

            System.out.println("Report saved to: " + filename);

        } catch (IOException e) {
            System.out.println("Error writing report");
        }
    }
}


