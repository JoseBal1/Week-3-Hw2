import java.util.ArrayList;

public class ReportGenerator {
    public void generateStudentReport(String studentId, StudentManager sm, EnrollmentManager em){
        Student s = sm.findStudent(studentId);
        if(s == null){
            System.out.println("Student not found");
            return;
        }
        System.out.println();
        System.out.println("Student Report");
        System.out.println(s);

        ArrayList<Enrollment> enrollments = em.getEnrollmentsByStudent(studentId);
        System.out.println("Students courses:");
        for (Enrollment e : enrollments) {
            System.out.println(e);
        }

        double gpa = em.calculateStudentGpa(studentId);
        System.out.println("GPA: " + gpa);
    }

    public void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em){
        Course c = cm.findCourse(courseCode);

        if (c == null) {
            System.out.println("Course not found");
            return;
        }

        System.out.println();
        System.out.println("Course Report");
        System.out.println(c);

        ArrayList<String> students = em.getStudentsInCourse(courseCode);

        System.out.println("Students:");
        for (String id : students) {
            System.out.println(id);
        }

        int count = em.getEnrollmentCount(courseCode);
        System.out.println("Enrollment Count: " + count);
    }

    public void generateMajorReport(String major, StudentManager sm){
        ArrayList<Student> students = sm.getStudentsByMajor(major);

        System.out.println();
        System.out.println("Major Report");
        System.out.println("Major: " + major);

        double total = 0;

        for (Student s : students) {
            System.out.println(s);
            total += s.getGpa();
        }
        double avg = 0;
        if(students.size() > 0){
            avg = total / students.size();
        }
        System.out.println("Average GPA: " + avg);
    }

    public void generateHonorRollReport(StudentManager sm, double minGpa){
        ArrayList<Student> honor = sm.getHonorStudents(minGpa);

        System.out.println();
        System.out.println("Honor Roll");
        System.out.println("Minimum GPA: " + minGpa);

        for (Student s : honor) {
            System.out.println(s);
        }
    }

}
