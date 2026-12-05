package task4;

public class Student implements Comparable<Student> {
    private final String name;
    private final int idNumber;

    public Student(String name, int idNumber) {
        this.name = name;
        this.idNumber = idNumber;
    }

    public int getIdNumber() {
        return idNumber;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }
    @Override
    public String toString() {
        return name + ": ID=" + idNumber;
    }
}
