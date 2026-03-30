/**
 * Name: James Ash
 * Date: 03-30-2026
 * Assignment: 5.4 Week 5 PA- Inheritance & Overriding
 * 
 * Main application class.
 * Demonstrates inheritance and overriding by creating
 * Animal and Cat objects, printing their properties,
 * updating them, and printing again.
 **/
public class App {
    public static void main(String[] args) {

        // Required header line
        System.out.println("\nJames Ash - Week 5 PA Inheritance and Overriding.");

        // Create objects
        Animal animal = new Animal("Roo", 2);
        Cat cat = new Cat("Fluffy", 4, "Meow");

        // Print original values
        animal.printAnimal();
        cat.printAnimal();

        // Update values
        animal.setName("Flipper");
        animal.setLegs(0);

        cat.setName("Garfield");
        cat.setLegs(4);
        cat.setSound("I'm HUNGRY");

        // Print updated values
        animal.printAnimal();
        cat.printAnimal();
    }
}