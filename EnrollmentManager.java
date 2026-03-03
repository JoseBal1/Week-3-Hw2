import java.util.ArrayList;
import java.util.Arrays;

public class EnrollmentManager {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enrollStudent(String studentId, String courseCode, String semester) {
        enrollments.add(new Enrollment(studentId, courseCode, semester));
    }
    public boolean dropEnrollment(String enrollmentId) {
        Enrollment enrollment = findEnrollment(enrollmentId);
        if (enrollment != null) {
            enrollments.remove(enrollment);
            return true;
        }
        return false;
    }
    public Enrollment findEnrollment(String enrollmentId){
        for (Enrollment enrollment : enrollments) {
            if(enrollment.getEnrollmentId().equals(enrollmentId)){
                return enrollment;
            }
        }
        return null;
    }
    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId){
        ArrayList<Enrollment> enrollmentsByStudent = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if(enrollment.getStudentId().equals(studentId)){
                enrollmentsByStudent.add(enrollment);
            }
        }
        return enrollmentsByStudent;
    }

    public ArrayList<Enrollment> getEnrollmentsByCourse(String courseCode){
        ArrayList<Enrollment> enrollmentsByCourse = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if(enrollment.getCourseCode().equals(courseCode)){
                enrollmentsByCourse.add(enrollment);
            }
        }
        return enrollmentsByCourse;
    }

    public void assignGrade(String enrollmentId, String grade){
        Enrollment enrollment = findEnrollment(enrollmentId);
        if(enrollment == null){
            System.out.println("Enrollment not found");
            return;
        }
        if(!Arrays.asList("A", "B", "C", "D", "F").contains(grade.toUpperCase())) {
            System.out.println("Invalid grade. Must be A,B,C,D,Or F");
            return;
        }
        enrollment.setGrade(grade.toUpperCase());
        System.out.println("Grade Updated");
    }

    public double calculateStudentGpa(String studentId){
        ArrayList<Enrollment> enrollments = getEnrollmentsByStudent(studentId);
        double total = 0.0;
        int coursesGraded = 0;
        if(enrollments.isEmpty()){
            return 0;
        }

        for (Enrollment enrollment : enrollments) {
            if(enrollment.getGrade() != null){
                total += enrollment.getGradePoints();
                coursesGraded++;
            }
        }
        if(coursesGraded == 0){
            return 0;
        }
        return total / coursesGraded;

    }
    public ArrayList<String> getStudentsInCourse(String courseCode){
        ArrayList<String> students = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if(enrollment.getCourseCode().equals(courseCode)){
                students.add(enrollment.getStudentId());
            }
        }
        return students;
    }
    public int getEnrollmentCount(String courseCode){
        int count = 0;
        for (Enrollment enrollment : enrollments) {
            if(enrollment.getCourseCode().equals(courseCode)){
                count++;
            }
        }
        return count;
    }
    public void printAllEnrollments(){
        if(enrollments.isEmpty()){
            System.out.println("No enrollments found");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }
}
