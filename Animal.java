/**
 * Name: James Ash
 * Date: 03-30-2026
 * Assignment: 5.4 Week 5 PA - Inheritance & Overriding
 * 
 * Animal class.
 * Superclass representing a generic Animal with properties
 * for name and number of legs, along with getters, setters,
 * and a print method.
 **/
public class Animal {

    private String name;
    private int legs;

    public Animal(String name, int legs) {
        this.name = name;
        this.legs = legs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLegs() {
        return legs;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public void printAnimal() {
        System.out.println("\nThe animal's name is " + name +
                " and it has " + legs + " legs.");
    }
}