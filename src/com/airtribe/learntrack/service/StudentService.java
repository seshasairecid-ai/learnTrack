package learntrack.service;

import learntrack.entity.Course;
import learntrack.entity.Student;

import java.util.*;

public class StudentService{
    public static ArrayList<Student> students=new ArrayList<>();

    public void addStudent(String firstName, String lastName, String email, String batch, boolean active){
        Student s=new Student(firstName,lastName,email,batch,active);
        students.add(s);
    }

    public static void activateOrDeactivate(int id,boolean isActive){
        Student s=fetchStudentById(id);
        s.setActive(isActive);
    }

    public static Student fetchStudentById(int searchId) {
        boolean isFound=false;
        for(Student s:students){
            if(s.getId()==searchId){
                studentDetails(s);
                isFound=true;
                return s;
            }
        }
        if(!isFound) System.out.println("Invalid student id");
        return null;
    }


    public static void listStudents(){
        System.out.println("Total students : "+ students.size());
        int count=1;
        for(Student s:students){
            System.out.println("\nstudent " + count++ + " details:");
            System.out.println("-----------------------------------\n");
            studentDetails(s);
        }
    }

    public static void studentDetails(Student s){
        System.out.println("Id is: " + s.getId());
        System.out.println("Full name is: " + s.getFirstName() + s.getLastName());
        System.out.println("Email is: " + s.getEmail());
        System.out.println("Batch is: " + s.getBatch());
        System.out.println("is Student active: " + s.isActive());
    }
}
