class Dogs {

    String name;
    int age;
    String breed;

    Dogs(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " is barking: Woof Woof!");
    }

    void spin() {
        System.out.println(name + " is spinning!");
    }

    void run() {
        System.out.println(name + " is running!");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
    }
}

public class Dog {

    void main() {

        Dogs dogs = new Dogs("Buddy", 3, "Golden Retriever");

        dogs.display();

        dogs.bark();
        dogs.spin();
        dogs.run();
    }
}