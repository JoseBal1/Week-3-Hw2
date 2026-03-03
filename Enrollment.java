public class Enrollment {
    private String enrollmentId;
    private String studentId;
    private String courseCode;
    private String grade;
    private String semester;
    private static int counter=1;

    public Enrollment( String studentId, String courseCode, String semester) {
        this.enrollmentId = "E" + String.format("%03d", counter++);
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.semester = semester;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public String getCourseCode() {
        return courseCode;
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public String getSemester() {
        return semester;

    }
    public void setSemester(String semester) {
        this.semester = semester;
    }
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }

    public double getGradePoints(){
        if(grade == null) return 0;
        switch(grade.toUpperCase()){
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0;
        }
    }

    public boolean isPassing(){
        return grade != null && !grade.equals("F");
    }

    @Override
    public String toString() {
        return "Enrollment ID: " + enrollmentId + ", Student: " + studentId + ", Course: " + courseCode + ", Grade: " + grade + ", Semester: " + semester;
    }

}
