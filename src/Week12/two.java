package Week12;
import java.util.InputMismatchException;
import java.util.Scanner;

class vehicle{

    String type;
    int price;

    public int count(int h){

        return price * h;

    }

}

class motor extends vehicle{

    motor(){

        type = "Motorcycle";
        price = 2000;

    }

    @Override
    public int count(int h){

        return price * h;

    }

}

class car extends vehicle{

    car(){

        type = "Car";
        price = 5000;

    }

    @Override
    public int count(int h){

        return price * h;

    }

}

class bus extends vehicle{

    bus(){

        type = "Bus";
        price = 10000;

    }

    @Override
    public int count(int h){

        return price * h;

    }

}

public class two {
    
    public static void main(String args[]){

        Scanner in = new Scanner(System.in);
        int c, h, total = 0, fee = 0;
        String name = "";

        while(true){

            try{

                System.out.print("Choose vehicle\n\n1. Motorcycle\n2. Car\n3. Bus\n\n");
                System.out.print("Choice: "); c = in.nextInt();
                System.out.print("Parked hours: "); h = in.nextInt();
                if (h <= 0)
                    throw new IllegalArgumentException();

                switch(c){

                    case 1:
                        motor m = new motor();
                        total = m.count(h);
                        name = m.type;
                        fee = m.price;
                        break;

                    case 2:
                        car ca = new car();
                        total = ca.count(h);
                        name = ca.type;
                        fee = ca.price;
                        break;

                    case 3:
                        bus b = new bus();
                        total = b.count(h);
                        name = b.type;
                        fee = b.price;
                        break;

                    default:
                        System.out.print("Please pick between 1-3.\n");

                }

                System.out.print("=== Receipt ===\n\n");
                System.out.print("Vehicle type: " + name
                                +"\nFee per hour: " + fee
                                +"\nParked hours: " + h
                                +"\nTotal fee: " + total);
                break;

            } catch (InputMismatchException e){

                System.out.print("Whole numbers please.\n");

            } catch (IllegalArgumentException e){

                System.out.print("Please enter a number above 0.\n");

            } finally{

                System.out.print("\n\n\n=== Current operation ended ===\n\n\n");
                in.nextLine();

            }

        }

        in.close();

    }

}
