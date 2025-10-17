package abstractClass;

//kelas Dog yang mengimplementasikan kelas abstrak Animal
public class Dog extends Animal {

    @Override
    public String makeSound(String name) {
        return name + " says Woof!";
    }    
}