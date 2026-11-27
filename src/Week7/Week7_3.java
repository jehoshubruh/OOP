package Week7;
import java.util.Scanner;

// UNFINISHED

public class Week7_3 {
    
    public static class item{

        private int code, stock;
        private double price;
        private String name;

        public void setCode(int c){

            code = c;

        }

        public void setStock(int s){

            stock = s;

        }

        public void setPrice(double p){

            price = p;

        }

        public void setName(String n){

            name = n;

        }

        item(String name, double price, int code, int stock){

            this.name = name;
            this.price = price;
            this.code = code;
            this.stock = stock;

        }

        public int getName(){

            return this.name;

        }

        public int getPrice(){

            return this.price;

        }

        public int getCode(){

            return this.code;

        }

        public int getStock(){

            return this.stock;

        }

    }

    public static void addStock()

    public static void sell()

    public static void total()

    public static void menu(){

        int c;

        while(true){

            switch(c){

                case 1:
                    addStock();
                    break;

                case 2:
                    sell();
                    break;

                case 3:
                    total

                case 4:
                    return;

                default:


            }

        }

    }

    public static void main(){



    }

}