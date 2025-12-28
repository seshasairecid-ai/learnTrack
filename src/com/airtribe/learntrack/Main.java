package learntrack;
import learntrack.entity.Course;
import learntrack.entity.Enrollment;
import learntrack.entity.Student;
import learntrack.enums.EnrollmentStatus;
import learntrack.exception.EntityNotFoundException;
import learntrack.repository.EnrollmentRepository;
import learntrack.repository.StudentRepository;
import learntrack.service.CourseService;
import learntrack.service.EnrollmentService;
import learntrack.service.StudentService;
import java.util.Scanner;
import static learntrack.constants.MenuOptions.*;
import static learntrack.util.InputValidator.*;

public class Main
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        int studentIdInput;
        boolean exit=true;
        int selection;
        while(exit){
            mainMenu();
            selection = takeNumberInput();
            switch (selection){
                case 1: //student management
                    boolean studentFlag=true;
                    while(studentFlag){
                        studentMenu();
                        selection=sc.nextInt();
                        switch (selection){
                            case 1: // add new student
                                StudentService s1=new StudentService();
                                Student s=addStudentQuestions();
                                if(s==null) {
                                    System.out.println("you have exceed max number of attempts, Start again");
                                    break;
                                }
                                if(s.getEmail()!=null)  s1.addStudentWithEmail(s.getFirstName(),s.getLastName(),s.getEmail(),s.getBatch(),s.isActive());
                                else s1.addStudentWithoutEmail(s.getFirstName(),s.getLastName(),s.getBatch(),s.isActive());
                                System.out.println("New student added");
                                break;
                            case 2: // list all students
                                StudentService.listStudents();
                                break;
                            case 3:// search student by id
                                if(StudentRepository.students.isEmpty()){
                                    System.out.println("There are no students registered yet.\n" + "Tip: Use “Add new student” from the menu to create the first student profile.\n");
                                    break;
                                }
                                System.out.println("Enter student Id");
//                                studentIdInput = sc.nextInt();
                                try{
//                                    StudentService.fetchStudentById(studentIdInput);
                                    StudentService.fetchStudentById();
                                }
                                catch (EntityNotFoundException e) {
                                    System.out.println(e.getMessage());
                                }

                                break;
                            case 4: // activate / deactivate a student
                                if(StudentRepository.students.isEmpty()){
                                    System.out.println("There are no students registered yet.\n" + "Tip: Use “Add new student” from the menu to create the first student profile.\n");
                                    break;
                                }
                                System.out.println("Enter student id");
                                sc.nextLine();
                                String studentIdVal=sc.nextLine();
                                if(numberInputValidator(studentIdVal)) {
                                    System.out.println("set student status to: (true / false)");
                                    String setStudentStatus = sc.nextLine();
                                    if (booleanInputValidator(setStudentStatus))
                                        StudentService.activateOrDeactivateStudent(Integer.parseInt(studentIdVal), Boolean.parseBoolean(setStudentStatus));
                                }
                                break;
                            case 5: // go back to 1st screen
                                studentFlag=false;
                                break;
                            default:
                                System.out.println("selection is invalid,\n Select a number between 1 to 5");
                        }
                    }
                    break;

                case 2: //course management
                    boolean courseflag=true;
                    while (courseflag){
                        courseMenu();
                        selection = takeNumberInput();
                        switch (selection){
                            case 1: // add new course
                                CourseService c1=new CourseService();
                                Course c=addCourseQuestions();
                                if(c==null) {
                                    System.out.println("you have exceed max number of attempts, Start again");
                                    break;
                                }
                                c1.addCourse(c.getCourseName(),c.getDescription(),c.getDurationInWeeks(),c.getStatus());
                                System.out.println("New course added");
                                break;
                            case 2: // list all courses
                                CourseService.listCourses();
                                break;
                            case 3: // activate or deactivate a course
                                System.out.println("enter courseId");
                                String courseId=sc.nextLine();
                                if(numberInputValidator(courseId)) {
                                    System.out.println("set course status to: (ACTIVE / COMPLETED / CANCELLED)");
                                    String setCourseStatus=sc.next();
                                    if(statusInputValidator(setCourseStatus)) {
                                        CourseService.activateOrDeactivateCourse(Integer.parseInt(courseId),setCourseStatus);
                                        System.out.println("course status updated successfully");
                                    }
                                }
                                break;
                            case 4: // go back to 1st screen
                                courseflag=false;
                                break;
                            default:
                                System.out.println("selection is invalid,\n Select a number between 1 to 4 ");
                        }
                    }
                    break;

                case 3: //enrollment management
                    boolean enrollmentFlag=true;
                    while (enrollmentFlag){
                        enrollmentMenu();
                        selection = takeNumberInput();
                        switch (selection){
                            case 1: // enroll a student in a course
                                EnrollmentService e1 = new EnrollmentService();
                                Enrollment e = studentCourseEnrollment();
                                if (e == null) {
                                    System.out.println("you have exceed max number of attempts, Start again");
                                    break;
                                }
                                e1.addEnrollment(e.getStudentId(), e.getCourseId(), e.getEnrollmentDate(), e.getStatus());
                                System.out.println("Enrollment is successful");
                                break;
                            case 2: //View enrollments for a student
                                if(EnrollmentRepository.enrollments.isEmpty()){
                                    System.out.println("There are no enrollments registered yet.\n" + "Tip: Use “Enroll a student in a course” from the menu to create the first enrollment.\n");
                                    break;
                                }
                                System.out.println("Enter student Id");
                                studentIdInput=sc.nextInt();
                                EnrollmentService.viewStudentEnrollments(studentIdInput);
                                break;
                            case 3: //Mark enrollment as completed/cancelled
                                if(EnrollmentRepository.enrollments.isEmpty()){
                                    System.out.println("There are no enrollments registered yet.\n" + "Tip: Use “Enroll a student in a course” from the menu to create the first enrollment.\n");
                                    break;
                                }
                                System.out.println("Enter student Id");
                                String studentId=sc.nextLine();
                                if(numberInputValidator(studentId)){
                                    System.out.println("Enter enrollment status (COMPLETED / CANCELLED)");
                                    String enrollmentStatus=sc.next();
                                    if(statusInputValidator(enrollmentStatus))
                                    {
                                        EnrollmentService.updateEnrollmentStatus(Integer.parseInt(studentId), EnrollmentStatus.enrollmentStatus.valueOf(enrollmentStatus));
                                        System.out.println("Enrollment status changed successfully");
                                    }
                                }
                                break;
                            case 4: // go back to 1st screen
                                enrollmentFlag=false;
                                break;
                            default:
                                System.out.println("selection is invalid,\n Select a number between 1 to 4 ");
                        }
                    }
                    break;

                case 4: //exit menu
                    exit=false;
                    System.out.println("Menu closed, thanks for using the application :)");
                    break;

                default: // handle invalid user input
                    System.out.println("\n!!! selection is invalid !!!\nSelect a number between 1 to 4");
                    break;
            }
        }
    }
}
