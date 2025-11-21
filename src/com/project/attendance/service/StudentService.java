package com.project.attendance.service;

import com.project.attendance.model.Student;
import com.project.attendance.storage.Database;
import java.util.List;
import java.util.Optional;

public class StudentService {

    private Database db;

    public StudentService(Database db) {
        this.db = db;
    }

    public void addStudent(String id, String name, String dept) {
        Student s = new Student(id, name, dept);
        db.saveStudent(s);
        System.out.println("Student added!");
    }

    public List<Student> listStudents() {
        return db.getAllStudents();
    }

    public Optional<Student> findById(String id) {
        return db.getAllStudents().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }
}

