package learntrack.service;

import learntrack.entity.Course;
import java.util.ArrayList;

public class CourseService {
    public static ArrayList<Course> courses=new ArrayList<>();

    public void addCourse(String courseName, String description, int durationInWeeks, boolean active){
        Course c=new Course(courseName,description,durationInWeeks,active);
        courses.add(c);
    }

    public static void activateOrDeactivate(int id,boolean isActive){
        Course c=fetchCourseById(id);
        c.setActive(isActive);
    }
    public static void listCourses() {
        System.out.println("Total courses : "+ courses.size());
        int count=1;
        for(Course c:courses){
            System.out.println("\ncourse " + count++ + " details:");
            System.out.println("-----------------------------------\n");
            courseDetails(c);
        }
    }

    public static Course fetchCourseById(int searchId) {
        boolean isFound=false;
        for(Course c:courses){
            if(c.getId()==searchId){
                isFound=true;
                return c;
            }
        }
        if(!isFound) System.out.println("Invalid course id");
        return null;
    }

    public static void courseDetails(Course c){
        System.out.println("Id is: " + c.getId());
        System.out.println("Course name : " + c.getCourseName());
        System.out.println("Description: " + c.getDescription());
        System.out.println("durationInWeeks is: " + c.getDurationInWeeks());
        System.out.println("is course active: " + c.isActive());
    }
}
