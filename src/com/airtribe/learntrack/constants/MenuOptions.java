package learntrack.constants;

import learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class MenuOptions {

    static Scanner sc=new Scanner(System.in);

    public static void mainMenu(){
        System.out.println("==== LearnTrack Console Menu ====\n");
        System.out.println("1. STUDENT MANAGEMENT");
        System.out.println("2. COURSE MANAGEMENT");
        System.out.println("3. ENROLLMENT MANAGEMENT");
        System.out.println("4. EXIT");
        System.out.println("-> Enter your choice (1-4)");
    }

    public static void studentMenu(){
        System.out.println("\n==== STUDENT MANAGEMENT MENU ====");
        System.out.println("-----------------------");
        System.out.println("1. Add new student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Deactivate a student");
        System.out.println("5. Go to Main menu\n");
        System.out.println("-> Enter your choice (1-5)");
    }

    public static void enrollmentMenu(){
        System.out.println("\n==== ENROLLMENT MANAGEMENT MENU ====\n");
        System.out.println("1. Enroll a student in a course");
        System.out.println("2. View enrollments for a student");
        System.out.println("3. Mark enrollment as completed/cancelled");
        System.out.println("4. Go to Main menu\n");
        System.out.println("-> Enter your choice (1-4)");
    }
    public static void courseMenu(){
        System.out.println("\n==== COURSE MANAGEMENT MENU ====\n");
        System.out.println("1. Add new course");
        System.out.println("2. View all courses");
        System.out.println("3. Activate/Deactivate a course");
        System.out.println("4. Go to Main menu\n");
        System.out.println("Enter your choice (1-4)");
    }

    public static ArrayList<String> addStudentQuestions(){
        ArrayList<String> studentsValues=new ArrayList<>();
        System.out.println("you are Adding a new student details\n");
        System.out.println("-----------------------");
        System.out.println("Enter student's first name");
        String firstName = sc.next();
        System.out.println("Enter student's last name");
        String lastName = sc.next();
        System.out.println("Enter student's email");
        String email = sc.next();
        System.out.println("Enter student's batch");
        String batch = sc.next();
        System.out.println("Is student active(true or false)");
        String active=sc.next();
        studentsValues.add(firstName);
        studentsValues.add(lastName);
        studentsValues.add(email);
        studentsValues.add(batch);
        studentsValues.add(active);
        return studentsValues;
    }

     public static ArrayList<String> addCourseQuestions() {
         ArrayList<String> courseValues=new ArrayList<>();
         System.out.println("you are adding a new course\n");

         System.out.println("Enter course name");
         courseValues.add(sc.next());
         System.out.println("Enter course description");
         sc.nextLine();
         courseValues.add(sc.nextLine());
         System.out.println("Enter course duration in weeks");
         courseValues.add(sc.next());
         System.out.println("Is student active(true or false)");
         courseValues.add(sc.next());
         return courseValues;
    }

}
