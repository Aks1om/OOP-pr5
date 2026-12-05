package task2;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        return Double.compare(second.getGpa(), first.getGpa());
    }

    public void quickSort(Student[] students) {
        quickSort(students, 0, students.length - 1);
    }

    private void quickSort(Student[] students, int left, int right) {
        if (left >= right) return;
        int i = left;
        int j = right;
        Student pivot = students[left + (right - left) / 2];
        while (i <= j) {
            while (compare(students[i], pivot) < 0) i++;
            while (compare(students[j], pivot) > 0) j--;
            if (i <= j) {
                Student temp = students[i];
                students[i++] = students[j];
                students[j--] = temp;
            }
        }
        if (left < j) quickSort(students, left, j);
        if (i < right) quickSort(students, i, right);
    }
}
