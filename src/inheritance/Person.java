package inheritance;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) { //konstruktor untuk inisialisasi atribut
        this.name = name;
        this.age = age;
    }

    public String getInfo() { //mengembalikan informasi person
        return name + " (" + age + " years old)";
    }

    public String getName() { //getter untuk name
        return name;
    }

    public int getAge() { //getter untuk age
        return age;
    }
}