package overloading;

public class Calculator {
    public int add (int a, int b) {
        return a + b; //menjumlahkan dua bilangan bulat
    }

    public double add (double a, double b) {
        return a + b; //menjumlahkan dua bilangan desimal
    }

    public int add (int a, int b, int c) {
        return a + b + c; //menjumlahkan tiga bilangan bulat
    }
}