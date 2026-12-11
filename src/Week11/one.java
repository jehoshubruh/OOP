package Week11;

public class one {
    
    public static void main(String args[]){

        int[] n = {10,20,30};

        try{

            System.out.print("A\n");
            System.out.print(n[3] + "\n");
            System.out.print("B\n");

        }

        catch (ArrayIndexOutOfBoundsException e){

            System.out.print("C\n");

        }

        finally {

            System.out.print("D\n");

        }

        System.out.print("E\n");

    }

}
