# Student Attendance Management System (Java)

This is a simple console-based Java project that manages student details and attendance using CSV file storage. It is designed for beginners and suitable for college project submissions.

## Overview
The system allows adding students, listing students, marking attendance, viewing attendance of a specific student, and exporting attendance reports in CSV format. Data is stored automatically in CSV files without any external database.

## Features
- Add new students
- List all students
- Mark attendance (present/absent)
- View attendance for a particular student
- Export attendance report to CSV
- Automatic creation of data folder and CSV files

## Project Structure
StudentAttendanceSystem
 └── src
      └── com
           └── project
                └── attendance
                     ├── Main.java
                     ├── model
                     │     ├── Student.java
                     │     └── AttendanceRecord.java
                     ├── storage
                     │     └── Database.java
                     ├── service
                     │     ├── StudentService.java
                     │     ├── AttendanceService.java
                     │     └── ReportService.java
                     └── util
                           └── Utils.java

## How to Run
Step 1: Compile the project  
javac -d out src/com/project/attendance/**/*.java  

Step 2: Run the project  
java -cp out com.project.attendance.Main  

## Data Storage
A folder named "data" is created automatically with two files:  
students.csv → Stores student ID, name, department  
attendance.csv → Stores student ID, date, present/absent  

## Sample CSV Format
students.csv example:  
S001,Rahul Kumar,CSE  
S002,Asha Sharma,IT  

attendance.csv example:  
S001,2025-01-20,1  
S002,2025-01-20,0  

## Architecture Summary
Model Layer: Student, AttendanceRecord  
Service Layer: StudentService, AttendanceService, ReportService  
Storage Layer: Database (file read/write)  
Utility Layer: Utils (Scanner and date parsing)  
Main Application: Menu and program flow  

## Future Enhancements
- GUI using JavaFX or Swing  
- Database version using MySQL or SQLite  
- Edit/delete student feature  
- Attendance percentage calculation  

## Author
ROOPAM SINGH 
VIT BHOPAL UNIVERSITY 
Year: 2025
