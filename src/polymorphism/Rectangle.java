package polymorphism;

public class Rectangle extends Shape { //kelas Rectangle yang mengextends kelas abstrak Shape
    private double height;
    private double width;

    public Rectangle(double length, double height) { //konstruktor untuk menginisialisasi panjang dan lebar persegi panjang
        this.height = length;
        this.width = width;
    }

    public double getArea() {
        return height * width; //menghitung luas persegi panjang
    }
}