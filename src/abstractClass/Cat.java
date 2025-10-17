package abstractClass;

//kelas Cat yang mengimplementasikan kelas abstrak Animal
public class Cat extends Animal {

    @Override
    public String makeSound(String name) {
        return name + " says Meow!";
    }    
}