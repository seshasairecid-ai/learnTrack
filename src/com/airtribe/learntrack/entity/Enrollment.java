package learntrack.entity;

import learntrack.enums.EnrollmentStatus;
import learntrack.util.IdGenerator;

import java.time.LocalDate;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private java.time.LocalDate enrollmentDate;
    private EnrollmentStatus.enrollmentStatus status;

    public Enrollment(int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus.enrollmentStatus status) {
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public Enrollment() {}

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public EnrollmentStatus.enrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus.enrollmentStatus status) {
        this.status = status;
    }

}
