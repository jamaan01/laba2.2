package ad241.pinyazenko.model;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private boolean completed;
    private LocalDate createdDate;

    public Task(int id, String title, boolean completed, LocalDate createdDate) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.createdDate = createdDate;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public LocalDate getCreatedDate() { return createdDate; }
}