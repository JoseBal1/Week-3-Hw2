import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }
    public boolean removeStudent(String studentId) {
        Student student = findStudent(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    public Student findStudent(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudentsByMajor(String major) {
        ArrayList<Student> studentsByMajor = new ArrayList<>();
        for (Student student : students) {
            if (student.getMajor().equals(major)) {
                studentsByMajor.add(student);
            }
        }
        return studentsByMajor;
    }

    public ArrayList<Student> getStudentsByYear(int year) {
        ArrayList<Student> studentsByYear = new ArrayList<>();
        for (Student student : students) {
            if (student.getYear() == year) {
                studentsByYear.add(student);
            }
        }
        return studentsByYear;
    }

    public ArrayList<Student> getHonorStudents(double minGPA) {
        ArrayList<Student> honorStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.getGpa() >= minGPA) {
                honorStudents.add(student);
            }
        }
        return honorStudents;
    }

    public double getAverageGpa() {
        double sum = 0;
        for (Student student : students) {
            sum += student.getGpa();
        }
        if(students.isEmpty()){
            return 0;
        }
        return sum / students.size();
    }

    public double getAverageGpaByMajor(String major) {
        ArrayList<Student> studentsByMajor = getStudentsByMajor(major);
        double sum = 0;
        for (Student student : studentsByMajor) {
            sum += student.getGpa();
        }
        if(studentsByMajor.isEmpty()){
            return 0;
        }
        return sum / studentsByMajor.size();
    }

    public void printAllStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public int getTotalStudents() {
        return students.size();
    }

    public ArrayList<String> getAllMajors(){
        ArrayList<String> majors = new ArrayList<>();
        for (Student student : students) {
            if(!majors.contains(student.getMajor())){
                majors.add(student.getMajor());
            }
        }
        return majors;
    }

}
