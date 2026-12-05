package task1;

public class Student  {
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
    public String toString() {
        return name + ": ID=" + idNumber;
    }
}
