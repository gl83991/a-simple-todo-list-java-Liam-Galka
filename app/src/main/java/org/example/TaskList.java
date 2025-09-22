package org.example;

import java.util.ArrayList;

public class TaskList {
    private ArrayList<Task> tasks;
    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    public void createNewTask(String description) {
        Task newTask = new Task(description);
        tasks.add(newTask);
    }


    public void createNewTaskCompleted(String description, boolean completed) {
        Task t = new Task(description);
        if (completed) {
            t.markAsCompleted();
        }
        tasks.add(t);
    }
    public void printAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            System.out.println((i + 1) + ". " + t.toString());
        }
    }
    public void markTaskCompleted(int taskNumber) {
        int index=taskNumber - 1;
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number." + taskNumber);
            return;
        }
        tasks.get(index).markAsCompleted();
    }
    public void markTaskIncomplete(int taskNumber) {
        int index=taskNumber - 1;
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number." + taskNumber);
            return;
        }
        tasks.get(index).markIncomplete();
    }
    public ArrayList<Task> getTasks() {
        return tasks;
    }
}
