import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course){
        if(!courses.contains(course)){
            courses.add(course);
        }
    }
    public Course findCourse(String courseCode){
        for(Course c : courses){
            if(c.getCourseCode().equals(courseCode)){
                return c;
            }
        }
        return null;
    }
    public ArrayList<Course> getCoursesByInstructor(String instructor){
        ArrayList<Course> coursesByInstructor = new ArrayList<>();
        for(Course c : courses){
            if(c.getInstructor().equals(instructor)){
                coursesByInstructor.add(c);
            }
        }
        return coursesByInstructor;
    }
    public ArrayList<Course> getAvailableCourses(String studentId, StudentManager studentManager, EnrollmentManager enrollmentManager){
        ArrayList<Course> availableCourses = new ArrayList<>();
        for(Course c : courses){
            boolean enrolled = false;
            for(Enrollment e: enrollmentManager.getEnrollmentsByStudent(studentId)){
                if(e.getCourseCode().equals(c.getCourseCode())){
                    enrolled = true;
                    break;
                }
            }
            if(enrolled) continue;

            boolean prerequisiteMet = true;
            for(String prerequisite : c.getPrerequisites()) {
                boolean passed = false;
                for (Enrollment e : enrollmentManager.getEnrollmentsByStudent(studentId)) {
                    if (e.getCourseCode().equalsIgnoreCase(prerequisite) && e.isPassing()) {
                        passed = true;
                        break;
                    }
                }
                if(!passed) prerequisiteMet = false;
            }
            if(prerequisiteMet){
                availableCourses.add(c);
            }
        }
        return availableCourses;
    }

    public void printAllCourses(){
        if(courses.isEmpty()){
            System.out.println("No Courses");
        }
        for(Course c : courses){
            System.out.println(c);
        }
    }
    public int getTotalCourses(){
        return courses.size();
    }
    public static void main(String[] args) {
        CourseManager courseManager = new CourseManager();
        courseManager.addCourse(new Course("CISC3130", "Data Structures", 3, "Dr. Smith", 30));
        courseManager.addCourse(new Course("MATH101", "Calculus I", 4, "Dr. Johnson", 25));

        EnrollmentManager enrollmentManager = new EnrollmentManager();
        enrollmentManager.enrollStudent("S001", "CISC3130", "Fall 2024");
        enrollmentManager.assignGrade("E001", "A");
        System.out.println("Student GPA: " + enrollmentManager.calculateStudentGpa("S001"));
    }
}
