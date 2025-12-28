package learntrack.entity;

import learntrack.enums.CourseStatus;
import learntrack.util.IdGenerator;

public class Course {

    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private CourseStatus.courseStatus status;

    public Course(){}

    public Course(String courseName, String description, int durationInWeeks, CourseStatus.courseStatus status) {
        this.id = IdGenerator.getNextCourseId();
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public CourseStatus.courseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus.courseStatus status) {
        this.status = status;
    }

}
