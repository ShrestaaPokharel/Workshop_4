package workshop4;
class Animals {
    String name;
    Animals(String name) {
        this.name = name;
        System.out.println("Animal constructor called");
    }
}
class Dogs extends Animal {
    private static int age;
	String breed;
    Dogs(String name, String breed) {
        super(name, age); 
        this.breed = breed;
        System.out.println("Dog constructor called");
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
    }
}
public class qno3 {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy", 0, "Labrador");
        d.display();
    }
}