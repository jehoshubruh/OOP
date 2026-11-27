package Week8;
public class Week8 {
    
    // 1. hierarchical inheritance

    static class employee{

        String name, title;
        int salary;

    }

    static class manager extends employee{

        String dep;
        int teamSize;

    }

    static class programmer extends employee{

        String lang, xp;

    }

    public static void main(String args[]){

        programmer e1 = new programmer();

        e1.name = "Aaron";
        e1.title = "Pro programmer";
        e1.salary = 69420;
        e1.lang = "Java and c++";
        e1.xp = "Super duper good (Source: trust me)";

        manager e2 = new manager();

        e2.name = "Mordeus";
        e2.title = "Founding father of brawl craft";
        e2.salary = 9999999;
        e2.dep = "Brawl stars";
        e2.teamSize = 10000;

        System.out.print("Hello everyone, this is our new employee, " + e1.name + 
                ".\n> They are a " + e1.title + " and they code in " + e1.lang + 
                ".\n> Their experience is " + e1.xp + 
                ".\n> And because of that, their salary is $" + e1.salary + " per day!!!\n\n");

        System.out.print("Oh and this is " + e2.name + 
                ".\n> They are the " + e2.title + " in the " + e2.dep + " department" + 
                ".\n> They manage about " + e2.teamSize + "members" + 
                ".\n> And because of that, their salary is $" + e2.salary + " per second because we all love Mordeus!!!\n\n");

    }

}
