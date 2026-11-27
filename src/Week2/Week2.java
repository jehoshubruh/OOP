package Week2;
import java.lang.Math;
import java.util.Scanner; 

public class Week2 {

    public static void main(String[] args) { 

        double length, surface, volume;

        Scanner cin = new Scanner(System.in);

        System.out.println("Surface area of a Dodecahedron");
        System.out.print("Edge length: "); length = cin.nextDouble();

        surface = 3 * Math.sqrt(25 + 10 * Math.sqrt(5)) * length * length;
        volume = (15 + 7 * Math.sqrt(5))/4 * length * length * length;

        System.out.println("Surafe area: " + surface);
        System.out.println("Volume of a Dodecahedron: " + volume);
    
        cin.close();

    }

}