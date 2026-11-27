package Week1;
import java.util.Scanner; 

public class shapeCalculator {

    public static void main(String[] args) { 

        double base, height, area, circ, radius;

        Scanner cin = new Scanner(System.in); 

        System.out.println("Area of a triangle");
        System.out.print("Base: "); base = cin.nextDouble(); 
        System.out.print("Height: "); height = cin.nextDouble();

        area = 0.5 * base * height;

        System.out.println("Result: " + area);

        System.out.println("\nArea of a rectangle");
        System.out.println("Base: "); base = cin.nextDouble();
        System.out.print("Height: "); height = cin.nextDouble();

        area = base * height;

        System.out.println("Result: " + area);

        System.out.println("\nCircumference of a circle");
        System.out.println("Radius: "); radius = cin.nextDouble();

        circ = 3.14 * 2 * radius;

        System.out.println("Result: " + circ);

        cin.close();

    }

}