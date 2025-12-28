package learntrack.repository;

import learntrack.entity.Course;
import learntrack.enums.CourseStatus;

import java.util.ArrayList;

public class CourseRepository {
    public static ArrayList<Course> courses=new ArrayList<>();
    public void createNewCourse(String courseName, String description, int durationInWeeks, CourseStatus.courseStatus active){
        courses.add(new Course(courseName,description,durationInWeeks,active));
    }
}
