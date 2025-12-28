package learntrack.util;

import learntrack.entity.Course;
import learntrack.entity.Student;
import learntrack.enums.EnrollmentStatus;
import learntrack.service.CourseService;
import learntrack.service.StudentService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputValidator {

    static Scanner sc = new Scanner(System.in);
    static String input;

    public static int takeNumberInput() {

        Scanner sc = new Scanner(System.in);
        int number;

        while (true) {
            try {
                number = sc.nextInt();   // read integer
                return number;          // valid number

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a valid integer.");
                sc.next();   // clear wrong input from buffer
            }
        }
    }

    public static boolean numberInputValidator(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (Exception e) {
            System.out.println("Invalid number. Enter a valid integer.");
            return false;
        }
    }

    public static boolean stringInputValidator(String input) {
        while (true) {
            if (    input.equalsIgnoreCase("true") ||
                    input.equalsIgnoreCase("false") ||
                    input.equalsIgnoreCase("null") || input.trim().isEmpty()) {
                System.out.println("Invalid input! Please enter correct value ");
                return false;
            } else {
                return true;
            }
        }
    }

    public static boolean emailValidator(String input) {

        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid email. Enter a valid email.");
            return false;
        }

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (input.matches(regex)) {
            return true;
        }

        System.out.println("Invalid email format.");
        return false;
    }

    public static boolean statusInputValidator(String input) {

        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid input! Enter COMPLETED, ACTIVE, or CANCELLED.");
            return false;
        }
        try {
            EnrollmentStatus.enrollmentStatus.valueOf(input.trim().toUpperCase());
            return true;
        } catch (Exception e) {
            System.out.println("Invalid input! Enter COMPLETED, ACTIVE, or CANCELLED.");
            return false;
        }
    }

    public static boolean booleanInputValidator(String input) {

        if (input == null) {
            System.out.println("Invalid boolean. Enter true or false.");
            return false;
        }

        if (input.equalsIgnoreCase("true") || input.equalsIgnoreCase("false")) {
            return true;
        }

        System.out.println("Invalid boolean. Enter true or false.");
        return false;
    }

    public static boolean dateInputValidator(String input) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate.parse(input, formatter);
            return true;
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Enter in DD/MM/yyyy format.");
            return false;
        }
    }

    public static boolean nameValidator(String input) {

        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid name. Enter alphabets only.");
            return false;
        }

        if (input.matches("^[A-Za-z ]+$")) {
            return true;
        }

        System.out.println("Invalid name. Only alphabets allowed.");
        return false;
    }

    public static boolean isStudentExist(String firstname,String lastname){
        for(Student temp: StudentService.students){
            String val=firstname+" "+lastname;
            if(val.equalsIgnoreCase(temp.getDisplayName())) {
                System.out.println("same student name already exist");
                return true;
            }
        }
        return false;
    }

    public static boolean isCourseExist(String courseName){
        for(Course c: CourseService.courses){
            if(courseName.equalsIgnoreCase(c.getCourseName())) {
                System.out.println("Course already exist");
                return true;
            }
        }
        return false;
    }



}
