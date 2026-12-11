package Week3;
import java.util.Scanner;

public class Week3 {
    
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        // 1. finds the bigger number between two number

        double a, b;

        System.out.println("1. Finds the bigger number between two number");
        System.out.print("Input number #1: "); a = input.nextDouble();
        System.out.print("Input number #2: "); b = input.nextDouble();

        if (a > b)
            System.out.println(a + " is bigger!\n");
        else
            System.out.println(b + " is bigger!\n");


        // 2. check if number is odd/even

        int c;

        System.out.println("2. Checks if number is odd/even");
        System.out.print("Input number: "); c = input.nextInt();

        if (c % 2 == 0)
            System.out.println("This number is even!\n");
        else 
            System.out.println("This number is odd!\n");


        // 3. add a discount after a certain value

        double d, discount;

        System.out.println("3. Adds a 20% discount after a certain value (>100)");
        System.out.print("Input value: $"); d = input.nextDouble();

        if (d > 100){

            discount = d * 0.2;
            d -= discount;
            System.out.println("Discounted price: $" + d + "\n");

        } else 
            System.out.println("No discount.\n");


        // 4. 0-6 weekday

        int e;

        System.out.println("4. Input a number from 0-6 and it'll output a weekday");
        System.out.print("Input number: "); e = input.nextInt();

        if (e == 0)
            System.out.println("Sunday");
        if (e == 1)
            System.out.println("Monday");
        if (e == 2)
            System.out.println("Tuesday");
        if (e == 3)
            System.out.println("Wednesday");
        if (e == 4)
            System.out.println("Thursday");
        if (e == 5)
            System.out.println("Friday");
        if (e == 6)
            System.out.println("Saturday");

        input.close();

    }

}
