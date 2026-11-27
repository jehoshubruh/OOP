package Week8;
public class Week8_2 {
    
    //2. Multilevel inheritance 

    static class fruits{}

    static class indonesian extends fruits{}

    static class snakeFruit extends indonesian{

        public void description(){

            System.out.print("Snake fruits:\nThey're scaly. No, they don't come from snakes.\n\n");

        }

    }

    static class durian extends indonesian{

        public void description(){

            System.out.print("Durians:\nThey're spiky. Some say they smell like rotten eggs.\n\n");

        }

    }

    static class rambutan extends indonesian{

        public void description(){

            System.out.print("Rambutans:\nThey're hairy. Some say they taste like lychees.\n\n");

        }

    }

    public static void main(String args[]){

        rambutan r = new rambutan();
        durian d = new durian();
        snakeFruit s = new snakeFruit();

        r.description();
        d.description();
        s.description();

    }

}
