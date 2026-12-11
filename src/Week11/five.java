package Week11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class five {
    
    public static void main(String args[]){

        int a,b;

        while(true){

            try{

                Scanner in = new Scanner(System.in);

                System.out.print("Input value A: "); a = in.nextInt();
                System.out.print("Input value B: "); b = in.nextInt();

                if(b == 0)
                    throw new ArithmeticException();

                break;

            }

            catch (InputMismatchException e){

                System.out.print("Please input a whole number.\n\n");

            }

            catch (ArithmeticException e){

                System.out.print("B cannot be 0.\n\n");

            }

            finally{

                System.out.print("=== Operation finished ===\n\n");

            }

        }

    }

}
