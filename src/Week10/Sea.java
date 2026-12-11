package Week10;
public class Sea extends Animal {
    private String fins;

    public Sea(String name, String habitat, int age, String fins) {
        super(name, habitat, age);
        this.fins = fins;
    }

    @Override
    public void move() {
        // Memanggil metode PROTECTED milik superclass menggunakan super
        super.movementLog("swim");
        System.out.println("\n-> " + name + " swims in the " + getHabitat() + " using " + fins + ".\n");
    }
}