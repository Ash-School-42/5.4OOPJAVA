/**
 * Name: James Ash
 * Date: 03-30-2026
 * Assignment: 5.4 Week 5 PA - Inheritance & Overriding
 * Subclass of Animal that represents a Cat. Adds a sound
 * property and overrides printAnimal to include cat-specific
 * information.
 **/
public class Cat extends Animal {

    private String sound;

    public Cat(String name, int legs, String sound) {
        super(name, legs);
        this.sound = sound;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    @Override
    public void printAnimal() {
        System.out.println("The cat's name is " + getName() +
                ", it has " + getLegs() +
                " legs and is making a " + sound + " sound.");
    }
}