package org.example;


public class App {
  public static void main(String[] args) {
    TaskList myTasks = new TaskList();

    myTasks.createNewTask("Do homework");
    myTasks.createNewTask("Wash dishes");
    myTasks.createNewTaskCompleted("Pay bills", true);

    System.out.println("My To-Do List:");
    myTasks.printAllTasks();

    myTasks.markTaskCompleted(2);
    System.out.println("\nAfter completing task 2:");
    myTasks.printAllTasks();

    myTasks.markTaskIncomplete(1);
    System.out.println("\nAfter completing task 1:");
    myTasks.printAllTasks();
  }
}
