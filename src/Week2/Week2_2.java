package Week2;
import java.util.Scanner;
import java.lang.Math;

public class Week2_2{

    public static void main(String[] args){

        double s, v, a;

        Scanner cin = new Scanner (System.in);

        System.out.print("Edge Length of Dodecahedron: "); a = cin.nextDouble();
        
        s = 3 * Math.sqrt(25 + 10 * Math.sqrt(5)) * a * a;
        v = (15 + 7 * Math.sqrt(5)) / 4 * a * a * a;

        System.out.println("Surface area: " + s);
        System.out.println("Volume: " + v);

        cin.close();

    }

}