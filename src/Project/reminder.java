package Project;

public class reminder extends note {

    private String deadline;

    reminder(String title, String deadline) {
        super(title);
        this.deadline = deadline;
    }

    @Override
    public String details() {
        return " [" + deadline + "]";
    }
}