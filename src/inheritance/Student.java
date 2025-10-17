package inheritance;

public class Student extends Person {
    private String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age); //memanggil konstruktor kelas induk Person
        this.studentId = studentId;
    }

    public String getStudentInfo() { //mengembalikan informasi student
        return getInfo() + ", Student ID: " + studentId;
    }

    public String getStudentId() { //getter untuk studentId
        return studentId;
    }   
}