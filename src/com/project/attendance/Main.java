package com.project.attendance;

import com.project.attendance.model.Student;
import com.project.attendance.service.StudentService;
import com.project.attendance.service.AttendanceService;
import com.project.attendance.service.ReportService;
import com.project.attendance.storage.Database;
import com.project.attendance.util.Utils;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Database db = new Database();
        StudentService studentService = new StudentService(db);
        AttendanceService attendanceService = new AttendanceService(db);
        ReportService reportService = new ReportService(db);

        while (true) {

            System.out.println("\n====== STUDENT ATTENDANCE SYSTEM ======");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Student Attendance");
            System.out.println("5. Export Student Report (CSV)");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            String choice = Utils.SC.nextLine().trim();

            switch (choice) {

                case "1" -> {
                    System.out.print("Enter student name: ");
                    String name = Utils.SC.nextLine();

                    System.out.print("Enter department: ");
                    String dept = Utils.SC.nextLine();

                    int nextId = studentService.listStudents().size() + 1;
                    String id = Utils.generateStudentId(nextId);

                    studentService.addStudent(id, name, dept);
                }

                case "2" -> {
                    List<Student> students = studentService.listStudents();
                    System.out.println("\nID | Name | Department");
                    System.out.println("-------------------------");
                    for (Student s : students) {
                        System.out.println(s.getId() + " | " + s.getName() + " | " + s.getDept());
                    }
                }

                case "3" -> {
                    System.out.print("Enter student ID: ");
                    String sid = Utils.SC.nextLine().trim();

                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = Utils.parseDate(Utils.SC.nextLine().trim());
                    if (date == null) break;

                    System.out.print("Present? (y/n): ");
                    boolean present = Utils.SC.nextLine().trim().equalsIgnoreCase("y");

                    attendanceService.markAttendance(sid, date, present);
                }

                case "4" -> {
                    System.out.print("Enter student ID: ");
                    String sid = Utils.SC.nextLine().trim();

                    System.out.println("\nDate | Present");
                    attendanceService.getAttendanceForStudent(sid)
                            .forEach(r -> System.out.println(r.getDate() + " | " + (r.isPresent() ? "Yes" : "No")));
                }

                case "5" -> {
                    System.out.print("Enter student ID: ");
                    String sid = Utils.SC.nextLine();

                    System.out.print("Enter output file name (e.g., report.csv): ");
                    String file = Utils.SC.nextLine();

                    reportService.exportStudentReport(sid, file);
                }

                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}


