package org.example;

public class Task {
    private String description;
    private boolean isCompleted;

    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }
    public String getDescription() {
        return description;
    }
    public boolean isCompleted() {
        return isCompleted;
    }
    public void markAsCompleted() {
        this.isCompleted = true;
    }
    public void markIncomplete() {
        this.isCompleted = false;
    }
    @Override
    public String toString() {
        String status = isCompleted ? "[X] " : "[ ] ";
        return status + " " + description;
    }
}
