package Week10;

public class Sky extends Animal {
    private double wing;

    public Sky(String name, String habitat, int age, double wings) {
        super(name, habitat, age);
        this.wing = wings;
    }

    @Override
    public void move() {
        // Memanggil metode PROTECTED milik superclass
        movementLog("fly");
        System.out.println("\n-> " + name + " flies in the the " + getHabitat() + " with " + wing + " branches of wings.\n");
    }
}