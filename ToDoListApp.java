import java.util.ArrayList;
import java.util.Scanner;

// Class to represent a Task
class Task {
    String title;
    boolean isCompleted;

    public Task(String title) {
        this.title = title;
        this.isCompleted = false;
    }

    public void markComplete() {
        this.isCompleted = true;
    }

    public void displayTask() {
        String status = (isCompleted) ? "[Completed]" : "[Pending]";
        System.out.println(title + " - " + status);
    }
}

public class ToDoListApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // THIS MUST BE INSIDE main()
        ArrayList<Task> tasks = new ArrayList<>();

        while (true) {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add a new task");
            System.out.println("2. Mark a task as completed");
            System.out.println("3. View all tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    tasks.add(new Task(title));
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available to mark complete!");
                        break;
                    }
                    System.out.println("Enter task number to mark complete:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i).title);
                    }
                    int index;
                    try {
                        index = Integer.parseInt(sc.nextLine().trim()) - 1;
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                        break;
                    }
                    if (index >= 0 && index < tasks.size()) {
                        tasks.get(index).markComplete();
                        System.out.println("Task marked as completed!");
                    } else {
                        System.out.println("Invalid task number!");
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks in the list!");
                    } else {
                        System.out.println("\nYour To-Do List:");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            tasks.get(i).displayTask();
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting the To-Do List App. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter between 1–4.");
            }
        }
    }
}
