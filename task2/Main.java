package task2;

public class Main {
    public static void main(String[] args) {
        Student[] students = {new Student("Анна", 4.5), new Student("Борис", 3.8), new Student("Вера", 4.9)};
        System.out.println("До сортировки:");
        for (Student student : students) System.out.println(student);
        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.quickSort(students);
        System.out.println("После сортировки по убыванию:");
        for (Student student : students) System.out.println(student);
    }
}
