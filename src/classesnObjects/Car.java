package classesnObjects;

//kelas Car untuk merepresentasikan objek mobil
public class Car { 
    private String brand;
    private String model;
    private int year; 

    public Car (String brand, String model, int year) { //konstruktor untuk inisialisasi atribut
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() { //getter untuk brand
        return brand;
    }

    public String getModel() { //getter untuk model
        return model;
    }

    public int getYear() { //getter untuk year
        return year;
    }

    public String getCarInfo() { //mengembalikan informasi mobil
        return year + " " + brand + " " + model;
    }
}