package Week10;
public class Animal {
    // Public: Bisa diakses dari mana saja
    public String name;
    
    // Private: Hanya bisa diakses di dalam kelas Hewan ini saja
    private String habitat;
    private int age;

    public Animal(String name, String habitat, int age) {
        this.name = name;
        this.habitat = habitat;
        this.age = age;
    }

    // Getter public untuk atribut private
    public int getage() {
        return age;
    }

    // Metode PROTECTED: Hanya bisa dipanggil oleh Hewan dan Subclass-nya
    protected String getHabitat() {
        return habitat;
    }

    // Metode PROTECTED: Hanya boleh dipicu oleh kelas internal atau turunan
    protected void movementLog(String moementType) {
        System.out.print(name + " " + moementType + " in " + habitat);
    }

    // Metode PUBLIC yang akan di-override (Polymorphism)
    public void move() {
        movementLog("main movement");
    }

    public void info() {
        System.out.print("\n==========\n\nName: " + name + "\nHabitat: " + habitat + "\nAge: " + age + " years old\n");
    }
}