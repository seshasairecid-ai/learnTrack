package learntrack.service;

import learntrack.entity.Course;
import learntrack.enums.CourseStatus;
import learntrack.exception.EntityNotFoundException;
import learntrack.repository.CourseRepository;

public class CourseService extends CourseRepository {

    public void addCourse(String courseName, String description, int durationInWeeks, CourseStatus.courseStatus status){
        createNewCourse(courseName,description,durationInWeeks,status);
    }

    public static void activateOrDeactivateCourse(int id,String status){
        Course c=fetchCourseById(id);
        if(c!=null) c.setStatus(CourseStatus.courseStatus.valueOf(status));
        else System.out.println("enter valid course id");
    }
    public static void listCourses() {
        if(courses.isEmpty()){
            System.out.println("There are no courses.\n" + "Tip: Use “Add new course” from the menu to create the first course.\n");
            return;
        }
        System.out.println("Total courses : "+ courses.size());
        int count=1;
        for(Course c:courses){
            System.out.println("\ncourse " + count++ + " details:");
            System.out.println("-----------------------------------\n");
            courseDetails(c);
        }
    }

    public static Course fetchCourseById(int CourseId) {
        for(Course c:courses){
            if(c.getId()==CourseId) return c;
        }
        throw new EntityNotFoundException("Course", CourseId);
    }

    public static void courseDetails(Course c){
        System.out.println("Id is: " + c.getId());
        System.out.println("Course name : " + c.getCourseName());
        System.out.println("Description: " + c.getDescription());
        System.out.println("Course duration In Weeks: " + c.getDurationInWeeks());
        System.out.println("Course status: " + c.getStatus());
    }
}
