package Project;

public class largeNote extends note {

    private String desc;

    largeNote(String title, String desc){

        this.title = title;
        this.desc = desc;

    }

    String details(){

        return "\n  > " + desc;

    }

}