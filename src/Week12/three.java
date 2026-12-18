package Week12;
import java.util.Scanner;


class delivery{

    String name;
    int weight;
    int price;

    int count(int weight){

        return price * weight;

    }

}

class regular extends delivery{

    int price = 10000;

}

class express extends delivery{

    int price = 20000;

    int count(int weight){

        return (price * weight) + 5000;

    }

}

class expressp extends express{

    int count(int weight){

        return ((price * weight) + 5000) + 10000;

    }

}

public class three {
    
    public static void main(String args[]){

        Scanner in = new Scanner(System.in);
        int c, w;
        String name;

        System.out.print("Select delivery type:\n\n1. Regular\n2. Express\n3. Express Premium\n0. Exit\n\n");
        System.out.print("Choice: "); c = in.nextInt();
        System.out.print("User name: "); name = in.nextLine(); in.nextLine();
        System.out.print("Object weight: "); w = in.nextInt();

        switch(c){

            case 1:
                

        }



        in.close();

    }

    public static void check() throws Exception{

        

    }

}
