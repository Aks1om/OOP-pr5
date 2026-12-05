package task1;

public class Main {
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;
            while (j >= 0 && students[j].getIdNumber() > current.getIdNumber()) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {new Student("Анна", 30), new Student("Борис", 10), new Student("Вера", 20)};
        System.out.println("До сортировки:");
        for (Student student : students) System.out.println(student);
        insertionSort(students);
        System.out.println("После сортировки:");
        for (Student student : students) System.out.println(student);
    }
}
