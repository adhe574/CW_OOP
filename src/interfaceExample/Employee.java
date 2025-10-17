package interfaceExample;

public class Employee implements Payable {
    private double salary; //atribut salary diatur sebagai private

    public Employee(double salary) {
        this.salary = salary; //inisialisasi atribut salary
    }

    @Override
    public double getPaymentAmount() {
        return salary; //mengembalikan nilai salary sebagai jumlah pembayaran
    }

    public double getSalary() { //getter untuk salary
        return salary;
    }

    public void setSalary(double salary) { //setter untuk salary
        this.salary = salary;
    }
}