package Week4;
import java.util.Scanner;

public class Task3and4 {

    public static void menu(Scanner input){

        int c, n;
        String field;

        System.out.println("\n=== Task Manager ===\n");
        System.out.println("1. Add note");
        System.out.println("2. Remove note");
        System.out.println("0. Exit\n");
        System.out.print("Input: "); c = input.nextInt();

        input.nextLine();

        switch (c) {

            case 1:
                System.out.print("Enter note: "); field = input.nextLine();
                System.out.print("Your note: " + field);
                break;

            case 2:
                System.out.print("Input note number to delete: "); n = input.nextInt();
                System.out.print("Number: " + n);
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid input, try again.");

        }

        menu(input);

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        menu(input);

        input.close();
        
    }
}