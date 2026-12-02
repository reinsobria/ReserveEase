import java.time.LocalDate;

public class Schedule {
    private String id;
    private LocalDate date;
    private String time;

    public Schedule(String id, LocalDate date, String time) {
        this.id = id;
        this.date = date;
        this.time = time;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}
