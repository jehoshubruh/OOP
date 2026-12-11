package Week11;
import java.util.Scanner;

public class four {
    
    public static void main(String args[]){

        Scanner in = new Scanner(System.in);
        int saldo, amount;

        while(true){

            try{

                System.out.print("Enter saldo: "); saldo = in.nextInt();
                System.out.print("Enter amount: "); amount = in.nextInt();

                tarikSaldo(saldo, amount);
                break;

            }

            catch (Exception e){

                System.out.println(e.getMessage());

            }

        }

    }

    public static void tarikSaldo(int saldo, int amount) throws Exception{

        try{

            if (amount <= 0)
                throw new Exception("Jumlah penarikan harus lebih dari 0\n");

            if (amount > saldo)
                throw new Exception("Saldo tidak mencukupi\n");

            System.out.print("Penarikan berhasil. Sisa saldo: " + (saldo - amount));

        }

        catch (Exception e){

            throw e;

        }

    }

}
