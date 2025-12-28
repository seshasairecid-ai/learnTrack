package learntrack.service;
import learntrack.entity.Student;
import learntrack.exception.EntityNotFoundException;
import learntrack.repository.StudentRepository;
import java.util.Scanner;
import static learntrack.util.InputValidator.numberInputValidator;


public class StudentService extends StudentRepository {
    static Scanner sc=new Scanner(System.in);

    public void addStudentWithEmail(String firstName, String lastName, String email, String batch, boolean active){
        createStudentWithEmail(firstName,lastName,email,batch,active);
    }

    public void addStudentWithoutEmail(String firstName, String lastName, String batch, boolean active){
        createStudentWithoutEmail(firstName,lastName,batch,active);
    }

    public static void activateOrDeactivateStudent(int id,boolean isActive){
        boolean isFound=false;
        for(Student s:students){
            if(s.getId()==id){
                s.setActive(isActive);
                isFound=true;
                System.out.println("student status changed successfully");
            }
        }
        if(!isFound) System.out.println("Invalid student id");
    }

    public static void removeStudent(int id){
        if(id>0 && id<students.size()){
            students.remove(id-1);
            return;
        }
        System.out.println("Invalid student id");
    }

    public static void fetchStudentById() {
        int attempts = 0,studentId=0;
        String StringId="";
        while (attempts < 2) {
            StringId= sc.nextLine();
            if (numberInputValidator(StringId)) {
                studentId=Integer.parseInt(StringId);
                break;
            } else attempts++;
        }
        if (attempts == 2) throw new EntityNotFoundException("Student", studentId);;
        for(Student s:students){
            if(s.getId()==studentId){
                studentDetails(s);
                return;
            }
        }
        throw new EntityNotFoundException("Student", studentId);
    }

    public static void listStudents(){
        if(students.isEmpty()){
            System.out.println("There are no students registered yet.\n" +
                                "Tip: Use “Add new student” from the menu to create the first student profile.\n");
            return;
        }
        System.out.println("Total students : "+ students.size());
        for(Student s:students){
            System.out.println("\nstudent " + s.getId() + " details:");
            System.out.println("-----------------------------\n");
            studentDetails(s);
        }
    }

    public static void studentDetails(Student s){
        System.out.println("Id : " + s.getId());
        System.out.println("Full name is: " + s.getDisplayName());
        System.out.println("Email is: " + s.getEmail());
        System.out.println("Batch is: " + s.getBatch());
        System.out.println("Is Student active: " + s.isActive());
    }
}
