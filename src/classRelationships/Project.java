package classRelationships;

public class Project {
    private String projectName;
    private Employee leader; // asosiasi dengan kelas Employee

    public Project(String projectName, Employee leader) {
        this.projectName = projectName;
        this.leader = leader;
    } // konstruktor untuk inisialisasi atribut

    public String getLeaderName() {
        return leader.getName();
    } //menggunakan metode dari kelas Employee untuk mendapatkan nama leader
}