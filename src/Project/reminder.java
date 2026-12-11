package Project;

public class reminder extends note {

    private String deadline;

    reminder(String title, String deadline){

        this.title = title;
        this.deadline = deadline;

    }

    String details(){

        return " [" + deadline + "]";

    }

}