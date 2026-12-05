package task3;

public class Main {
    public static Student[] mergeLists(Student[] first, Student[] second) {
        Student[] result = new Student[first.length + second.length];
        for (int i = 0; i < first.length; i++) result[i] = first[i];
        for (int i = 0; i < second.length; i++) result[first.length + i] = second[i];
        mergeSort(result, new Student[result.length], 0, result.length);
        return result;
    }

    private static void mergeSort(Student[] students, Student[] temp, int left, int right) {
        if (right - left <= 1) return;
        int middle = left + (right - left) / 2;
        mergeSort(students, temp, left, middle);
        mergeSort(students, temp, middle, right);
        int i = left;
        int j = middle;
        int k = left;
        while (i < middle && j < right) {
            if (students[i].getIdNumber() <= students[j].getIdNumber()) temp[k++] = students[i++];
            else temp[k++] = students[j++];
        }
        while (i < middle) temp[k++] = students[i++];
        while (j < right) temp[k++] = students[j++];
        for (int n = left; n < right; n++) students[n] = temp[n];
    }

    public static void main(String[] args) {
        Student[] first = {new Student("Анна", 30), new Student("Борис", 10)};
        Student[] second = {new Student("Вера", 20), new Student("Глеб", 15)};
        Student[] result = mergeLists(first, second);
        System.out.println("Объединённый отсортированный массив:");
        for (Student student : result) System.out.println(student);
    }
}
