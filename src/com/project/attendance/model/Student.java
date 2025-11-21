package com.project.attendance.model;

public class Student {
    private String id;
    private String name;
    private String dept;

    public Student(String id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }

    @Override
    public String toString() {
        return id + "," + name + "," + dept;
    }
}
