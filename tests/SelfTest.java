package tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import pr5.Student;
import pr5.StudentSorts;
import pr5.SortingStudentsByGPA;
import pr6.collections.MyArrayList;
import pr6.files.FileTasks;

public class SelfTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    private static void badIndex(Runnable action) {
        try { action.run(); throw new AssertionError("Ожидалась ошибка индекса"); }
        catch (IndexOutOfBoundsException expected) { /* Ожидаемая ошибка. */ }
    }
    private static Student student(int id, double grade) { return new Student("Студент", id, grade); }
    public static void main(String[] args) throws IOException {
        Student a = student(Integer.MAX_VALUE, 4), b = student(-1, 5), c = student(Integer.MIN_VALUE, 4);
        Student[] data = {a, b, c, student(-1, 5)};
        StudentSorts.insertionSort(data);
        for (int i = 1; i < data.length; i++) check(data[i - 1].compareTo(data[i]) <= 0, "Вставки");
        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        comparator.quickSort(data);
        for (int i = 1; i < data.length; i++) check(comparator.compare(data[i - 1], data[i]) <= 0, "Быстрая сортировка");
        List<Student> merged = StudentSorts.mergeLists(List.of(a, c), List.of(b, b));
        check(merged.size() == 4 && merged.get(0) == c && merged.get(3) == a, "Слияние");
        for (int i = 1; i < merged.size(); i++) check(merged.get(i - 1).compareTo(merged.get(i)) <= 0, "Порядок слияния");
        for (Student[] small : new Student[][] { {}, {a}, {a, a, a} }) {
            StudentSorts.insertionSort(small); comparator.quickSort(small);
        }
        check(StudentSorts.mergeLists(List.of(), List.of()).isEmpty(), "Пустое слияние");
        check(StudentSorts.mergeLists(List.of(a), List.of()).get(0) == a, "Одиночное слияние");

        MyArrayList<String> list = new MyArrayList<>();
        list.add("а"); list.add(null); list.add("в"); list.add(1, "б");
        check(list.size() == 4 && list.contains(null), "Рост и null");
        check(list.get(1).equals("б") && list.set(1, "Б").equals("б"), "get/set");
        check(list.remove((Object) null) && list.remove(0).equals("а"), "Удаление");
        check(!list.remove((Object) "нет") && Arrays.equals(list.toArray(), new Object[] {"Б", "в"}), "toArray");
        Object[] copy = list.toArray(); copy[0] = "другое";
        check(list.get(0).equals("Б"), "Копия массива");
        badIndex(() -> list.get(-1)); badIndex(() -> list.get(list.size()));
        badIndex(() -> list.add(list.size() + 1, "x")); badIndex(() -> list.remove(-1));

        Path dir = Files.createTempDirectory("oop-pr5-");
        Path file = dir.resolve("тест.txt");
        try {
            try { FileTasks.read(file.toString()); throw new AssertionError("Ожидалась ошибка отсутствующего файла"); }
            catch (IOException expected) { /* Файл ещё не существует. */ }
            FileTasks.write(file.toString(), "Привет", false);
            check(FileTasks.read(file.toString()).equals("Привет"), "Запись и чтение UTF-8");
            FileTasks.write(file.toString(), "Замена", false);
            check(FileTasks.read(file.toString()).equals("Замена"), "Замена");
            FileTasks.write(file.toString(), " и добавление", true);
            check(FileTasks.read(file.toString()).equals("Замена и добавление"), "Добавление");
        } finally {
            Files.deleteIfExists(file); Files.deleteIfExists(dir);
        }
        System.out.println("Все самопроверки пройдены.");
    }
}
