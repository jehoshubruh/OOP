package Project;

public class largeNote extends note {

    private String desc;

    largeNote(String title, String desc) {
        super(title);
        this.desc = desc;
    }

    @Override
    public String details() {
        return "\n  > " + desc;
    }
}