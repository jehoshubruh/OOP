package Week10;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Animal Animal = null;
        String name, habitat;
        int age;

        while(true){

            System.out.print("1. Land\n2. Sky\n3. Sea\n0. Exit\n\n");

            System.out.print("Choice: "); int c = in.nextInt();
            in.nextLine();

            switch(c){

                case 1:
                    System.out.print("Name: "); name = in.nextLine();
                    System.out.print("Habitat: "); habitat = in.nextLine();
                    System.out.print("Age: "); age = in.nextInt();
                    System.out.print("Amount of legs: "); int legs = in.nextInt();
                    Animal = new Land(name, habitat, age, legs);
                    Animal.info();
                    Animal.move(); 
                    break;

                case 2:
                    System.out.print("Name: "); name = in.nextLine();
                    System.out.print("Habitat: "); habitat = in.nextLine();
                    System.out.print("Age: "); age = in.nextInt();
                    System.out.print("Bracanhes of wings: "); double wings = in.nextDouble();
                    Animal = new Sky(name, habitat, age, wings);
                    Animal.info();
                    Animal.move(); 
                    break;

                case 3:
                    System.out.print("Name: "); name = in.nextLine();
                    System.out.print("Habitat: "); habitat = in.nextLine();
                    System.out.print("Age: "); age = in.nextInt();
                    in.nextLine();
                    System.out.print("Type of fin: "); String fins = in.nextLine();
                    Animal = new Sea(name, habitat, age, fins);
                    Animal.info();
                    Animal.move(); 
                    break;

                case 0:
                    in.close();
                    return;

                default:
                    System.out.print("Not allowed.\n");

            }

        }
            
    }

}
