import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        boolean running = true;

        while (running) {
            System.out.println("\n ❀ TO-DO LIST ❀ ");
            System.out.println("1. Add a new task");
            System.out.println("2. View current tasks");
            System.out.println("3. Complete a task");
            System.out.println("4. Delete a task");
            System.out.println("5. Exit");
            System.out.println("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number (1-5)");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter task title: ");
                    String title = scanner.nextLine();
                    Task added = taskManager.addTask(title);
                    System.out.println("Added: " + added);
                }
                case 2 -> taskManager.listTasks();
                case 3 -> {
                    System.out.println("Enter id of your completed task: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        if (taskManager.markCompleted(id)) {
                            System.out.println("Marked task as completed!");
                        } else {
                            System.out.println("Task with ID " + id + " not found");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Enter a number");
                    }
                }
                case 4 -> {
                    System.out.println("Enter ID of a task to delete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        if (taskManager.deleteTask(id)) {
                            System.out.println("Task has been deleted!");
                        } else {
                            System.out.println("Task with ID " + id + " not found");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Enter a number");
                    }
                }
                case 5 -> running = false;

                default -> System.out.println("Invalid option. Please choose a number 1-5");
            }
        }
        scanner.close();
    }
}
