package lesson_2_6;

import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        Student s1 = new Student("Иван", "Группа 1", 1, Map.of("Математика", 5, "Физика", 4));
        Student s2 = new Student("Мария", "Группа 1", 1, Map.of("Математика", 2, "Физика", 2)); // Двоечница
        Student s3 = new Student("Петр", "Группа 2", 2, Map.of("Математика", 3, "Физика", 3));
        Student s4 = new Student("Анна", "Группа 2", 2, Map.of("Математика", 5, "Физика", 5));

        Set<Student> students = new HashSet<>(Arrays.asList(s1, s2, s3, s4));

        System.out.println("--- Исходный список ---");
        students.forEach(System.out::println);

        removeBadStudents(students);
        promoteStudents(students);

        System.out.println("\n--- После обработки ---");
        students.forEach(System.out::println);

        System.out.println("\n--- Студенты 3 курса ---");
        printStudents(students, 3);
    }

    public static void removeBadStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3.0);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3.0) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}