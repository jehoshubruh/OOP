package Week7;
import java.util.Scanner;

public class Week7_2 {
    
    public static class student{

        private int id, task, mid, finals;
        private String name;

        public void setTask(int t){

            task = t;

        }

        public void setMid(int m){

            mid = m;

        }

        public void setFinals(int f){

            finals = f;

        }

        public void setId(int i){

            id = i;

        }

        public void setName(String n){

            name = n;

        }

        student(int id, int task, int mid, int finals, String name){

            this.id = id;
            this.task = task;
            this.mid = mid;
            this.finals = finals;
            this.name = name;

        }

        public int getTask(){

            return this.task;

        }

        public int getMid(){

            return this.mid;

        }

        public int getFinals(){

            return this.finals;

        }

        public int getId(){

            return this.id;

        }

        public String getName(){

            return this.name;

        }

    }

    public static void main(String args[]){

        student s1 = new student(1, 80, 75, 90, "Aaron");
        String status;
        double score = (s1.getTask() * 0.3) + (s1.getMid() * 0.3) + (s1.getFinals() * 0.4);
        
        if (score >= 60)
            status = "Pass";

        else
            status = "Fail";

        System.out.print("=== Student data ===\n\n"
                        +"ID            : " + s1.getId() + "\n"
                        +"Name          : " + s1.getName() + "\n"
                        +"Task score    : " + s1.getTask() + "\n"
                        +"Midterm Score : " + s1.getMid() + "\n"
                        +"Finals Score  : " + s1.getFinals() + "\n\n"
                        +"Total score   : " + score + "\n"
                        +"Status        : " + status + "\n"
        );

    }

}
