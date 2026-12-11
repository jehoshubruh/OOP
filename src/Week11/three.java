package Week11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class three {
    
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        while(true){

            try{

                System.out.print("Enter age: "); int age = sc.nextInt();
                System.out.print("Age: " + age + "\n");
                break;

            } 

            catch(InputMismatchException e){

                System.out.print("Must be a number\n");

            }

            catch(Exception e){

                System.out.print("error\n");

            }

            finally{

                sc.nextLine();

            }

        }

    }

}
