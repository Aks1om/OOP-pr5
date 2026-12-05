package pr5;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student[] students = {new Student("Анна", 30, 4.5), new Student("Борис", 10, 3.8), new Student("Вера", 20, 4.9)};
        StudentSorts.insertionSort(students);
        System.out.println("Вставки по ID: " + Arrays.toString(students));
        new SortingStudentsByGPA().quickSort(students);
        System.out.println("Быстрая сортировка по баллу: " + Arrays.toString(students));
        List<Student> merged = StudentSorts.mergeLists(Arrays.asList(students), List.of(new Student("Глеб", 15, 4.0)));
        System.out.println("Слияние по ID: " + merged);
    }
}
