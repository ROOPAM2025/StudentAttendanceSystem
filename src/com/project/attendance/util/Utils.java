package com.project.attendance.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Utils {

    public static final Scanner SC = new Scanner(System.in);

    public static LocalDate parseDate(String input) {
        try {
            return LocalDate.parse(input);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date! Use YYYY-MM-DD");
            return null;
        }
    }

    public static String generateStudentId(int num) {
        return String.format("S%03d", num);
    }
}


