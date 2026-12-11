package Week10;

public class Land extends Animal {
    private int legs;

    public Land(String name, String habitat, int age, int legs) {
        super(name, habitat, age);
        this.legs = legs;
    }

    @Override
    public void move() {
        // Memanggil metode PROTECTED milik superclass
        movementLog("walk");
        System.out.println("\n-> " + name + " (age: " + getage() + " yo) walks in the " + getHabitat() + " with " + legs + " legs.\n");
    }
}