package polymorphism;

public class Circle extends Shape { //kelas Circle yang mengextends kelas abstrak Shape
    private double radius;

    public Circle(double radius) { //konstruktor untuk menginisialisasi jari-jari lingkaran
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius; //menghitung luas lingkaran
    }
}