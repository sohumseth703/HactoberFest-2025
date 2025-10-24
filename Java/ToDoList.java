/*
 * Simple To-Do List App in Java
 * Contributor: Sohum Seth
 * GitHub: https://github.com/sohumseth703
 * Hacktoberfest 2025 Contribution
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        int choice;

        System.out.println("=== Welcome to Simple To-Do List App ===");

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println("Task added!");
                }
                case 2 -> {
                    System.out.println("\nYour Tasks:");
                    if (tasks.isEmpty()) System.out.println("No tasks added yet!");
                    else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Enter task number to remove: ");
                    int taskNo = sc.nextInt();
                    if (taskNo > 0 && taskNo <= tasks.size()) {
                        tasks.remove(taskNo - 1);
                        System.out.println("Task removed!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                }
                case 4 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 4);

        sc.close();
    }
}
