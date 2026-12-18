package Week12;
import java.util.InputMismatchException;
import java.util.Scanner;

class animal{

    public String sound(){

        return "";

    }

}

class cat extends animal{

    @Override
    public String sound(){

        return "Cat says: meow.";

    }

}

class dog extends animal{

    @Override
    public String sound(){

        return "Dog says: woof.";

    }

}

public class one {
    
    public static void main(String args[]){

        int c;
        Scanner in = new Scanner(System.in);
        animal a;

        try{

            System.out.print("Animal sounds\n\n1. Cat\n2. Dog\n\n");
            System.out.print("Choice: "); c = in.nextInt();

            switch(c){

                case 1:
                    a = new cat();
                    System.out.print(a.sound());
                    break;

                case 2:
                    a = new dog();
                    System.out.print(a.sound());
                    break;

                default:
                    System.out.print("Please pick between 1-2.\n");

            }

        } catch (InputMismatchException e){

            System.out.print("Please use numbers.\n\n");

        }

        in.close();

    }

}
