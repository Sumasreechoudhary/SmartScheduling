package scheduler;

public class Task {
    private String title;
    private String date;
    private String time;
    
    public Task(String title, String date, String time) {
        this.title = title;
        this.date = date;
        this.time = time;
    }
    
    public String toString() {
        return title + " - " + date + " @ " + time;
    }
    
    public String toCSV() {
        return title + "," + date + "," + time;
    }
}
