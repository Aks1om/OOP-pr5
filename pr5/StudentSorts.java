package pr5;

import java.util.ArrayList;
import java.util.List;

public class StudentSorts {
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;
            while (j >= 0 && students[j].compareTo(current) > 0) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static List<Student> mergeLists(List<Student> first, List<Student> second) {
        List<Student> result = new ArrayList<>(first);
        result.addAll(second);
        mergeSort(result, 0, result.size());
        return result;
    }

    // Правая граница диапазона не включается.
    private static void mergeSort(List<Student> list, int left, int right) {
        if (right - left <= 1) return;
        int middle = left + (right - left) / 2;
        mergeSort(list, left, middle);
        mergeSort(list, middle, right);
        List<Student> merged = new ArrayList<>();
        int i = left, j = middle;
        while (i < middle && j < right) {
            if (list.get(i).compareTo(list.get(j)) <= 0) merged.add(list.get(i++));
            else merged.add(list.get(j++));
        }
        while (i < middle) merged.add(list.get(i++));
        while (j < right) merged.add(list.get(j++));
        for (int k = 0; k < merged.size(); k++) list.set(left + k, merged.get(k));
    }
}
