package com.project.attendance.storage;

import com.project.attendance.model.AttendanceRecord;
import com.project.attendance.model.Student;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class Database {

    private static final String DATA_DIR = "data";
    private static final String STUDENT_FILE = DATA_DIR + "/students.csv";
    private static final String ATT_FILE = DATA_DIR + "/attendance.csv";

    public Database() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));

            if (!Files.exists(Paths.get(STUDENT_FILE)))
                Files.createFile(Paths.get(STUDENT_FILE));

            if (!Files.exists(Paths.get(ATT_FILE)))
                Files.createFile(Paths.get(ATT_FILE));

        } catch (IOException e) {
            System.out.println("Error creating files");
        }
    }

    public void saveStudent(Student s) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE, true))) {
            bw.write(s.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving student");
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] p = line.split(",");
                list.add(new Student(p[0], p[1], p[2]));
            }

        } catch (IOException ignored) {}

        return list;
    }

    public void saveAttendance(AttendanceRecord r) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ATT_FILE, true))) {
            bw.write(r.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving attendance");
        }
    }

    public List<AttendanceRecord> getAllAttendance() {
        List<AttendanceRecord> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ATT_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] p = line.split(",");
                LocalDate date = LocalDate.parse(p[1]);
                boolean present = p[2].equals("1");

                list.add(new AttendanceRecord(p[0], date, present));
            }

        } catch (IOException ignored) {}

        return list;
    }
}


