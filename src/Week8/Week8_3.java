package Week8;
public class Week8_3 {
    
    // 3. Hybrid inheritance

    static class person{

        String name;
        int age;

        public void introduction(){

            System.out.print("Hello, my name is " + name +
                            ". I'm " + age + " years old!\n");

        }

    }

    static class son extends person{

        String job, hobby;

        public void work(){

            System.out.print("My hobby is " + hobby + 
                            ", which is why i'm a " + job + "\n\n");

        }

    }

    static class daughter extends person{

        String job, hobby;

        public void work(){

            System.out.print("My hobby is " + hobby + 
                            ", which is why i'm a " + job + "\n\n");

        }

    }

    static class sonChild extends son{

        String style;

        public void art(){

            System.out.print("I like to draw " + style + "\n\n");

        }

    }

    static class daughterChild extends daughter{

        String lang;

        public void code(){

            System.out.print("I code in " + lang + "\n\n");

        }

    }

    public static void main(String args[]){

        person joshua = new person();
        joshua.name = "Joshua";
        joshua.age = 77;
        joshua.introduction();
        System.out.println();

        son razvan = new son();
        razvan.name = "Razvan";
        razvan.age = 48;
        razvan.job = "Astrophysicist";
        razvan.hobby = "Stargrazing";
        razvan.introduction();
        razvan.work();

        sonChild alex = new sonChild();
        alex.name = "Alex";
        alex.age = 18;
        alex.hobby = "Stargrazing";
        alex.style = "Abstract";
        alex.introduction();
        alex.art();

        daughter maizell = new daughter();
        maizell.name = "Maizell";
        maizell.age = 47;
        maizell.job = "Architect";
        maizell.hobby = "Drawing";
        maizell.introduction();
        maizell.work();

        daughterChild mars = new daughterChild();
        mars.name = "Mars";
        mars.age = 17;
        mars.hobby = "Computers";
        mars.lang = "Assembly";
        mars.introduction();
        mars.code();

    }

}
