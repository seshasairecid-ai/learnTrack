package learntrack;
import learntrack.service.CourseService;
import learntrack.service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;

import static learntrack.constants.MenuOptions.*;

public class Main
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        boolean exit=false;
        int selection;
        while(!exit){
            mainMenu();
            selection = sc.nextInt();
            switch (selection){

                case 1: //student management
                    boolean studentFlag=false;
                    while(!studentFlag){
                        studentMenu();
                        selection=sc.nextInt();
                        switch (selection){
                            case 1: // add new student
                                StudentService s1=new StudentService();
                                ArrayList<String> studentvals=addStudentQuestions();
                                s1.addStudent(studentvals.get(0),studentvals.get(1),studentvals.get(2),studentvals.get(3),Boolean.parseBoolean(studentvals.get(4)));
                                break;
                            case 2: // list all students
                                StudentService.listStudents();
                                break;
                            case 3: // search student by id
                                System.out.println("Enter student Id");
                                int searchId = sc.nextInt();
                                StudentService.fetchStudentById(searchId);
                                break;
                            case 4: // activate / deactivate a student
                                System.out.println("enter student Id");
                                int studentId=sc.nextInt();
                                System.out.println("set student status to: (true / false)");
                                boolean setStudentStatus=sc.nextBoolean();
                                StudentService.activateOrDeactivate(studentId,setStudentStatus);
                                break;
                            case 5: // go back to main menu
                                studentFlag=true;
                                break;
                            default:
                                System.out.println("selection is invalid,\n Select a number between 1 to 5");
                        }
                    }
                    break;

                case 2: //course management
                    boolean courseflag=false;
                    while (!courseflag){
                        courseMenu();
                        selection = sc.nextInt();
                        switch (selection){
                            case 1: // add new course
                                CourseService c1=new CourseService();
                                ArrayList<String> coursevals=addCourseQuestions();
                                c1.addCourse(coursevals.get(0),coursevals.get(1),Integer.parseInt(coursevals.get(2)),Boolean.parseBoolean(coursevals.get(3)));
                                break;
                            case 2: // list all courses
                                CourseService.listCourses();
                                break;
                            case 3: // activate or deactivate a course
                                System.out.println("enter courseId");
                                int courseId=sc.nextInt();
                                System.out.println("set course status to: (true / false)");
                                boolean setCourseStatus=sc.nextBoolean();
                                CourseService.activateOrDeactivate(courseId,setCourseStatus);
                                break;
                            case 4: // go back to main menu
                                courseflag=true;
                                break;
                            default:
                                System.out.println("selection is invalid,\n Select a number between 1 to 4 ");

                        }
                    }
                    break;

                case 3: //enrollment management
                    break;
                case 4: //exit menu
                    exit=true;
                    System.out.println("Menu closed, thanks for using the application :)");
                    break;
                default: // handle invalid user input
                    System.out.println("\n!!! selection is invalid !!!\nSelect a number between 1 to 4");
                    break;
            }
        }

    }

}
