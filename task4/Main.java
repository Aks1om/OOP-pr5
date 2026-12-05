package task4;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Анна", 10);
        Student equal = new Student("Борис", 10);
        Student greater = new Student("Вера", 20);
        System.out.println("Меньший ID: " + student.compareTo(greater));
        System.out.println("Равный ID: " + student.compareTo(equal));
        System.out.println("Больший ID: " + greater.compareTo(student));
    }
}
