package Experiment;

// PartB_StreamStudentFilter.java
import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " (" + marks + "%)";
    }
}

public class PartB_StreamStudentFilter {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Shraddha", 92),
                new Student("Gulshan", 68),
                new Student("Aman", 88),
                new Student("Bhavesh", 74),
                new Student("Riya", 81)
        );

        System.out.println("All Students:");
        students.forEach(System.out::println);

        System.out.println("\nStudents scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)              // filter condition
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))  // sort by marks ascending
                .map(s -> s.name)                       // extract names
                .forEach(System.out::println);          // print names
    }
}

