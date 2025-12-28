package learntrack.repository;

import learntrack.entity.Enrollment;
import learntrack.enums.EnrollmentStatus;
import java.time.LocalDate;
import java.util.ArrayList;

public class EnrollmentRepository {
    public static ArrayList<Enrollment> enrollments=new ArrayList<>();

    public void createNewEnrollment(int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus.enrollmentStatus status){
        enrollments.add(new Enrollment(studentId,courseId,enrollmentDate,status));
    }
}
