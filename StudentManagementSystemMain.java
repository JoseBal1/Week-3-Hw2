import java.util.*;


public class StudentManagementSystemMain {
    public static void main(String[] args) {
        StudentManager students = new StudentManager();
        CourseManager courses = new CourseManager();
        EnrollmentManager enrollments = new EnrollmentManager();
        ReportGenerator reports = new ReportGenerator();


        students.addStudent(new Student("001","Jaden", "Smith", "Jadsm@cuny.edu", 3.0, "Music",1 ));
        students.addStudent(new Student("002","James", "White", "JamesWh1@cuny.edu", 3.3, "Science",3 ));
        students.addStudent(new Student("003","Tyler", "Jones", "TyJones20@cuny.edu", 3.5, "Engineering",4 ));
        students.addStudent(new Student("004","Evan", "Fong", "EvanF13@cuny.edu", 2.8, "Computer Science",1 ));
        students.addStudent(new Student("005","Mark", "John", "MarkJo32@cuny.edu", 3.1, "Film Production",2 ));
        students.addStudent(new Student("006","Hailie", "Tide", "HalTide4@cuny.edu", 3.0, "History",1 ));
        students.addStudent(new Student("007","Frank", "Miller", "FrankMill12@cuny.edu", 2.5, "Biology",2 ));
        students.addStudent(new Student("008","Hannah", "Spring", "HanSpr19@cuny.edu", 3.1, "Physics",3 ));
        students.addStudent(new Student("009","Ian", "Kim", "Iankim@cuny.edu", 3.0, "Computer Science",1 ));
        students.addStudent(new Student("010","David", "Brown", "DavidB31@cuny.edu", 3.5, "Art",4 ));

        courses.addCourse(new Course("CISC3130", "Data Structures", 4, "Professor Jack", 30));
        courses.addCourse(new Course("MATH101", "Calculus I", 4, "Professor Hall", 35));
        courses.addCourse(new Course("PHYS201", "Physics I", 4, "Professor Johnson", 30));
        courses.addCourse(new Course("HIST110", "World History", 3, "Professor Jill", 30));
        courses.addCourse(new Course("BIOL150", "Biology Basics", 3, "Professor Watson", 25));

        enrollments.enrollStudent("001", "CISC3130", "Fall 2024");
        enrollments.enrollStudent("002", "MATH101", "Fall 2024");
        enrollments.enrollStudent("003", "CISC3130", "Fall 2024");
        enrollments.enrollStudent("004", "PHYS201", "Fall 2024");
        enrollments.enrollStudent("005", "MATH101", "Fall 2024");

        Scanner input = new Scanner(System.in);
        boolean quit = false;
        while(!quit) {
            System.out.println();
            System.out.println("Student Management System Menu");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Find Student");
            System.out.println("4. List All Students");
            System.out.println("5. Add Course");
            System.out.println("6. Enroll Student in Course");
            System.out.println("7. Assign Grade");
            System.out.println("8. Calculate Student GPA");
            System.out.println("9. Generate Report");
            System.out.println("10. Exit");

            int choice = input.nextInt();
            input.nextLine();
            switch(choice) {
                case 1:
                    System.out.println("Student ID:");
                    String id = input.nextLine();

                    System.out.println("First Name:");
                    String first = input.nextLine();

                    System.out.println("Last Name:");
                    String last = input.nextLine();

                    System.out.println("Email:");
                    String email = input.nextLine();

                    System.out.println("GPA:");
                    double gpa = input.nextDouble();

                    System.out.println("Major:");
                    input.nextLine();
                    String major = input.nextLine();

                    System.out.println("Year:");
                    int year = input.nextInt();

                    students.addStudent(new Student(id, first, last, email, gpa, major, year));
                    System.out.println("Student Added");
                    break;

                case 2:
                    System.out.println("Student ID to remove:");
                    String removeId = input.nextLine();

                    boolean removed = students.removeStudent(removeId);
                    System.out.println("Removed: " + removed);
                    break;

                case 3:
                    System.out.println("Student ID to find:");
                    String findId = input.nextLine();

                    Student s = students.findStudent(findId);
                    if(s == null){
                        System.out.println("Student not found");
                    } else {
                        System.out.println(s);
                    }
                    break;

                case 4:
                    students.printAllStudents();
                    break;

                case 5:
                    System.out.println("Course Code:");
                    String code = input.nextLine();

                    System.out.println("Course Name:");
                    String name = input.nextLine();

                    System.out.println("Credits:");
                    int credits = input.nextInt();

                    System.out.println("Instructor:");
                    input.nextLine();
                    String instructor = input.nextLine();

                    System.out.println("Max Enrollment:");
                    int max = input.nextInt();

                    courses.addCourse(new Course(code,name,credits,instructor,max));
                    System.out.println("Course Added");
                    break;

                case 6:
                    System.out.println("Student ID:");
                    String sid = input.nextLine();

                    System.out.println("Course Code:");
                    String ccode = input.nextLine();

                    System.out.println("Semester:");
                    String semester = input.nextLine();

                    enrollments.enrollStudent(sid,ccode,semester);
                    System.out.println("Enrollment Added");
                    break;

                case 7:
                    System.out.println("Enrollment ID:");
                    String enrollmentId = input.nextLine();

                    System.out.println("Grade (A,B,C,D,F):");
                    String grade = input.nextLine();

                    enrollments.assignGrade(enrollmentId,grade);
                    break;

                case 8:
                    System.out.println("Student ID:");
                    String gpaId = input.nextLine();

                    double calculated = enrollments.calculateStudentGpa(gpaId);
                    System.out.println("GPA: " + calculated);
                    break;

                case 9:
                    System.out.println("\nSelect which report you'd like to view");
                    System.out.println("1. Student Report");
                    System.out.println("2. Course Report");
                    System.out.println("3. Major Report");
                    System.out.println("4. Honor Roll Report");
                    int option = input.nextInt();
                    input.nextLine();
                    switch(option) {
                        case 1:
                            System.out.println("Student ID:");
                            String student = input.nextLine();
                            reports.generateStudentReport(student, students, enrollments);
                            break;
                        case 2:
                            System.out.println("Course Code:");
                            String courseCode = input.nextLine();
                            reports.generateCourseReport(courseCode, courses, enrollments);
                            break;
                        case 3:
                            System.out.println("Major:");
                            String majorName = input.nextLine();
                            reports.generateMajorReport(majorName, students);
                            break;
                        case 4:
                            System.out.println("Minimum GPA:");
                            double min = input.nextDouble();
                            reports.generateHonorRollReport(students, min);
                            break;
                        default:
                            System.out.println("Invalid option");
                    }


                    break;

                case 10:
                    quit = true;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
