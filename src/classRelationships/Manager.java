package classRelationships;

public class Manager extends Person {
    private Task task; //atribut task. asosiasi dengan kelas Task
    
    public Manager(String name) {
        super(name); //memanggil konstruktor kelas induk Person
    } 

    public void setTask(Task task) {
        this.task = task;
    } //setter untuk atribut task

    public String getTaskName() {
        return task != null ? task.getTaskName() : null;
    } //menggunakan metode dari kelas Task untuk mendapatkan nama task  
}