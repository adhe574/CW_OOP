package encapsulation;

public class Student {
    private String name; // atribut name diatur sebagai private
    private int age; // atribut age diatur sebagai private

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) { // setter untuk name
        this.name = name;
    }

    public int getAge() { // getter untuk age
        return age;
    }

    public void setAge(int age) { // setter untuk age
        this.age = age;
    }
}