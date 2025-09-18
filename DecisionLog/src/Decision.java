import java.time.LocalDate;

public class Decision {
    private LocalDate date;
    private String person;
    private String component;
    private int importance;
    private String description;

    public Decision(LocalDate date, String person, String component, int importance, String description) {
        this.date = date;
        this.person = person;
        this.component = component;
        this.importance = importance;
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getPerson() {
        return person;
    }

    public String getComponent() {
        return component;
    }

    public int getImportance() {
        return importance;
    }

    public String getDescription() {
        return description;
    }
}