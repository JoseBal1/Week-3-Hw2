import java.util.*;
import java.util.List;

public class ArrayListOperationsDemo {
    public static void main(String[] args) {
        Student [] array = {
                new Student("S001","Alice","Smith","a@u.edu",3.8,"CS",2),
                new Student("S002","Bob","Jones","b@u.edu",3.5,"Math",3),
                new Student("S003","Charlie","Brown","c@u.edu",3.9,"CS",2)};
        List<Student> list = Arrays.asList(array);
        ArrayList<Student> studentList = new ArrayList<>(list);
        studentList.add(new Student("S004","David","White","d@u.edu",3.2,"Physics",1));
        studentList.remove(0);


        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S005","James","Brown", "Jb@cuny.edu",3.5,"CS",2 ));
        students.add(new Student("S006","Tyler","Dell", "TD@cuny.edu",3.0,"Math",3 ));
        students.add(new Student("S007","Dan","White", "Dw@cuny.edu",3.7,"Science",4 ));

        System.out.println("Array List Version");
        Student [] array2 = students.toArray(new Student[students.size()]);
        for (Student student : studentList) {
            System.out.println(student);
        }
        System.out.println();
        System.out.println("Array Verison");
        for (Student student : array2) {
            System.out.println(student);
        }
        System.out.println();
        List<Student> students2 =students.subList(0,1);
        students2.get(0).setMajor("Math");
        for (Student student : students2) {
            System.out.println(student);
        }
        System.out.println();
        System.out.println("Sorted by GPA (Descending)");
        Collections.sort(students, (s1, s2) ->
                Double.compare(s2.getGpa(), s1.getGpa()));

        for (Student s : students) {
            System.out.println(s.getFullName() + " " + s.getGpa());
        }
        System.out.println();

        System.out.println("Sorted by Last Name");
        Collections.sort(students,
                Comparator.comparing(Student::getLastName));

        for (Student s : students) {
            System.out.println(s.getFullName());
        }
        System.out.println();

        System.out.println("Searching Demo");
        Student search = students.get(0);
        System.out.println("Contains? " + students.contains(search));
        System.out.println("IndexOf: " + students.indexOf(search));
        Collections.sort(students,
                Comparator.comparing(Student::getLastName));
        int index = Collections.binarySearch(students, search, Comparator.comparing(Student::getLastName));
        System.out.println("Binary Search Index: " + index);
    }
}
