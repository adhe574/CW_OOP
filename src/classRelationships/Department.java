package classRelationships;

public class Department {
    private String name;
    private Manager manager; //atribut manager. asosiasi dengan kelas Manager

    public Department(String name) {
        this.name = name;
    } // konstruktor untuk inisialisasi atribut

    public void setManager(Manager manager) {
        this.manager = manager;
    } //setter untuk atribut manager

    public String getManagerName() {
        return manager != null ? manager.getName() : null;
    } //menggunakan metode dari kelas Manager untuk mendapatkan nama manager
}