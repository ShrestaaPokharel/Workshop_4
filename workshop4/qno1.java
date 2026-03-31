package workshop4;

class Animal {
    String name;
    int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Dog extends Animal {
    String breed;

    // Constructor
    Dog(String name, int age, String breed) {
        super(name, age);   // calling parent constructor
        this.breed = breed;
    }

    void show() {
        display(); // parent method
        System.out.println("Breed: " + breed);
    }
}

public class qno1 {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy", 3, "Labrador");
        d.show();
    }
}