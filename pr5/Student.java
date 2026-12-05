package pr5;

public class Student implements Comparable<Student> {
    private final String name;
    private final int idNumber;
    private final double gpa;

    public Student(String name, int idNumber, double gpa) {
        this.name = name;
        this.idNumber = idNumber;
        this.gpa = gpa;
    }

    public int getIdNumber() { return idNumber; }
    public double getGpa() { return gpa; }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }

    @Override
    public String toString() { return name + ": ID=" + idNumber + ", балл=" + gpa; }
}
