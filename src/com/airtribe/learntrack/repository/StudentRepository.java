package learntrack.repository;

import learntrack.entity.Student;
import java.util.ArrayList;


public class StudentRepository {
    public static ArrayList<Student> students=new ArrayList<>();

    public static void createStudentWithEmail(String firstName, String lastName, String email, String batch, boolean active){
        students.add(new Student(firstName,lastName,email,batch,active));
    }

    public static void createStudentWithoutEmail(String firstName, String lastName, String batch, boolean active){
        students.add(new Student(firstName,lastName,batch,active));
    }
}
