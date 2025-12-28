package learntrack.constants;

import learntrack.entity.Course;
import learntrack.entity.Enrollment;
import learntrack.entity.Student;
import learntrack.enums.CourseStatus;
import learntrack.enums.EnrollmentStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import static learntrack.util.InputValidator.*;

public class MenuOptions {

    private static String stringInput;
    private static int attempts;

    static Scanner sc = new Scanner(System.in);

    public static void mainMenu() {
        System.out.println("==== LearnTrack Console Menu ====\n");
        System.out.println("1. STUDENT MANAGEMENT");
        System.out.println("2. COURSE MANAGEMENT");
        System.out.println("3. ENROLLMENT MANAGEMENT");
        System.out.println("4. EXIT");
        System.out.print("-> Enter your choice (1-4): ");
    }

    public static void studentMenu() {
        System.out.println("\n==== STUDENT MANAGEMENT MENU ====");
        System.out.println("-----------------------");
        System.out.println("1. Add new student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Activate / Deactivate a student");
        System.out.println("5. Go to Main menu\n");
        System.out.print("-> Enter your choice (1-5): ");
    }

    public static void courseMenu() {
        System.out.println("\n==== COURSE MANAGEMENT MENU ====\n");
        System.out.println("1. Add new course");
        System.out.println("2. View all courses");
        System.out.println("3. change course status ( ACTIVE / COMPLETED / CANCELLED)");
        System.out.println("4. Go to Main menu\n");
        System.out.print("Enter your choice (1-4): ");
    }

    public static void enrollmentMenu() {
        System.out.println("\n==== ENROLLMENT MANAGEMENT MENU ====\n");
        System.out.println("1. Enroll a student in a course");
        System.out.println("2. View enrollments for a student");
        System.out.println("3. change enrollment status ( ACTIVE /COMPLETED / CANCELLED");
        System.out.println("4. Go to Main menu\n");
        System.out.print("-> Enter your choice (1-4): ");
    }

    public static Student addStudentQuestions() {
        Student s = new Student();
        System.out.println("you are Adding a new student details\n");
        System.out.println("------------------------------------");
        System.out.println("Enter student's first name");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (nameValidator(stringInput)) {
                s.setFirstName(stringInput);
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("Enter student's last name");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (nameValidator(stringInput)) {
                s.setLastName(stringInput);
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;
        if (isStudentExist(s.getFirstName(), s.getLastName())) return null;

        System.out.println("do you want to add email (yes [y] / no [n])");
        stringInput = sc.nextLine();
        if (stringInput.equalsIgnoreCase("y")) {
            System.out.println("Enter student's email");
            attempts = 0;
            while (attempts < 2) {
                stringInput = sc.nextLine();
                if (emailValidator(stringInput)) {
                    s.setEmail(stringInput);
                    break;
                } else attempts++;
            }
        }
        if (attempts == 2) return null;

        System.out.println("Enter student's batch");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (stringInputValidator(stringInput)) {
                s.setBatch(stringInput);
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("Is student active(true or false)");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (booleanInputValidator(stringInput)) {
                s.setActive(Boolean.parseBoolean(stringInput));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;
        return s;
    }

    public static Course addCourseQuestions() {
        Course c = new Course();
        System.out.println("you are adding a new course\n");
        System.out.println("---------------------------");
        System.out.println("Enter course name");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (nameValidator(stringInput)) {
                c.setCourseName(stringInput);
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;
        if (isCourseExist(c.getCourseName())) return null;

        System.out.println("Enter course description");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (stringInputValidator(stringInput)) {
                c.setDescription(stringInput);
                break;
            }
        }
        if (attempts == 2) return null;
        System.out.println("Enter course duration in number of weeks");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (numberInputValidator(stringInput)) {
                c.setDurationInWeeks(Integer.parseInt(stringInput));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("what is course status( ACTIVE / COMPLETED / CANCELLED)");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (statusInputValidator(stringInput)) {
                c.setStatus(CourseStatus.courseStatus.valueOf(stringInput.toUpperCase()));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;
        return c;
    }

    public static Enrollment studentCourseEnrollment() {
        Enrollment e = new Enrollment();
        System.out.println("your are enrolling a student in a course\n");
        System.out.println("----------------------------------------");
        System.out.println("Enter student id");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (numberInputValidator(stringInput)) {
                e.setStudentId(Integer.parseInt(stringInput));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("Enter course id");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (numberInputValidator(stringInput)) {
                e.setCourseId(Integer.parseInt(stringInput));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("Enter enrollment date");
        attempts = 0;
        while (attempts < 2) {
            String input = sc.nextLine();
            if (dateInputValidator(input)) {
                LocalDate date = LocalDate.parse(input, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                e.setEnrollmentDate(date);
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;

        System.out.println("what is enrollment status( ACTIVE / COMPLETED / CANCELLED)");
        attempts = 0;
        while (attempts < 2) {
            stringInput = sc.nextLine();
            if (statusInputValidator(stringInput)) {
                e.setStatus(EnrollmentStatus.enrollmentStatus.valueOf(stringInput.toUpperCase()));
                break;
            } else attempts++;
        }
        if (attempts == 2) return null;
        return e;
    }
}

