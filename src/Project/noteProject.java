package Project;
import java.util.ArrayList;
import java.util.Scanner;

public class noteProject {

    public static void err() {

        System.out.print("Invalid input, try again!\n");

    }

    public static void allnotes(ArrayList<note> n) {

        for (int i = 0; i < n.size(); i++) {
            
            System.out.print((i + 1) + ". " + n.get(i).getTitle() + n.get(i).details() + "\n");

        }

    }

    public static void add(Scanner in, ArrayList<note> n) {

        int c;
        String title;

        System.out.print("\n=== Note Type ===\n"
                        +"1. Normal note\n"
                        +"2. Large note\n"
                        +"3. Reminder\n"
                        +"0. Exit\n\n");

        System.out.print("Choice: ");
        
        try {

            c = in.nextInt();
            in.nextLine();

        } catch (java.util.InputMismatchException e) {

            in.nextLine();
            err();
            return;

        }

        switch (c){

            case 1:

                System.out.print("Enter field: "); title = in.nextLine();

                n.add(new normalNote(title));
                break;

            case 2:

                String desc;

                System.out.print("Enter field: "); title = in.nextLine();
                System.out.print("Enter description: "); desc = in.nextLine();

                n.add(new largeNote(title, desc));
                break;

            case 3:

                String deadline; 

                System.out.print("Enter field: "); title = in.nextLine();
                System.out.print("Enter deadline (Day/Month/Year): "); deadline = in.nextLine();

                n.add(new reminder(title, deadline));
                break;

            case 0:

                return;

            default:

                err();

        }

    }

    public static void rem(Scanner in, ArrayList<note> n) {

        int r;

        System.out.print("Remove note (enter number): ");

        try {

            r = in.nextInt();
            in.nextLine();

        } catch (java.util.InputMismatchException e) {

            in.nextLine();
            err();
            return;

        }

        if (r < 1 || r > n.size()) {

            err();
            return;

        }

        n.remove(r - 1);

    }

    public static void menu(Scanner in, ArrayList<note> n) {

        int c;

        while (true){

            System.out.print("\n=== All Notes ===\n\n");

            if (n.isEmpty())
                System.out.print("Empty!\n");

            else
                allnotes(n);

            System.out.print("\n=== Options ===\n\n"
                            +"1. Add note\n"
                            +"2. Remove note\n"
                            +"0. Exit\n\n");

            System.out.print("Choice: ");

            try {

                c = in.nextInt();
                in.nextLine();

            } catch (java.util.InputMismatchException e) {

                in.nextLine();
                err();
                continue;

            }

            switch (c) {

                case 1:
                    add(in, n);
                    break;

                case 2:
                    rem(in, n);
                    break;

                case 0:
                    return;

                default:
                    err();

            }

        }

    }



    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<note> n = new ArrayList<>();

        menu(in, n);

        in.close();

    }

}
