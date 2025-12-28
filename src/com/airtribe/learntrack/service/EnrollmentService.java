package learntrack.service;
import learntrack.entity.Enrollment;
import learntrack.enums.EnrollmentStatus;
import learntrack.exception.EntityNotFoundException;
import learntrack.repository.EnrollmentRepository;
import java.time.LocalDate;

public class EnrollmentService extends EnrollmentRepository {

    public void addEnrollment(int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus.enrollmentStatus status){
        createNewEnrollment(studentId,courseId,enrollmentDate,status);
    }

    public static void viewStudentEnrollments(int studentId) {
        fetchEnrollmentByStudentId(studentId);
    }

    public static void updateEnrollmentStatus(int studentId,EnrollmentStatus.enrollmentStatus status){
        for(Enrollment e: enrollments){
            if(e.getStudentId()==studentId) {
                e.setStatus(status);
                return;
            }
        }
    }

    public static void fetchEnrollmentByStudentId(int studentId) {
        boolean enrollmentsFound=false;
        for(Enrollment e:enrollments){
            if(e.getStudentId()==studentId){
                enrollmentDetails(e);
                enrollmentsFound=true;
            }
        }
        if(!enrollmentsFound) throw new EntityNotFoundException("Enrollment", studentId);
    }

    public static void enrollmentDetails(Enrollment e){
        System.out.println("Enrollment Id is: " + e.getId());
        System.out.println("Student Id is: " + e.getStudentId());
        System.out.println("Course Id is: " + e.getCourseId());
        System.out.println("Enrollment date is: " + e.getEnrollmentDate());
        System.out.println("Enrollment status is: " + e.getStatus());
    }
}
