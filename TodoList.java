import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TodoList {
    private static final String FILE_NAME = "tasks.txt";

    public static void main(String args[]) {
        ArrayList<String> tasks = new ArrayList<>();
        loadTasksFromFile(tasks);
        
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- To-Do-List ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Remove Task");
            System.out.println("4. Exit");
            int choice = 0;
            try {
                System.out.print("Choose an option: ");
                choice = sc.nextInt();
                sc.nextLine(); 
            } catch (InputMismatchException e) {
                System.out.println("Error!, Please Enter a valid Number (1-4)");
                sc.nextLine(); 
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.print("Enter the task: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    saveTasksToFile(tasks); 
                    System.out.println("Task Added!");
                    break;
                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("Your list is empty!");
                    } else {
                        System.out.println("Your Tasks: ");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + "." + tasks.get(i));
                        }
                    }
                    break;
                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to remove!");
                        break;
                    }
                    try {
                        System.out.print("Enter task number to remove: ");
                        int tasknum = sc.nextInt();
                        if (tasknum > 0 && tasknum <= tasks.size()) {
                            tasks.remove(tasknum - 1);
                            saveTasksToFile(tasks); 
                            System.out.println("Task is removed");
                        } else {
                            System.out.println("Invalid task number");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error!, Please Enter a valid Number");
                        sc.nextLine();
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting.....GoodBye!");
                    break;
                default:
                    System.out.println("Invalid Choice, Try again");
            }
        }
        sc.close();
    }

    private static void saveTasksToFile(ArrayList<String> tasks) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (String task : tasks) {
                writer.write(task + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks to file: " + e.getMessage());
        }
    }

    private static void loadTasksFromFile(ArrayList<String> tasks) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String task = fileScanner.nextLine();
                if (!task.trim().isEmpty()) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks from file: " + e.getMessage());
        }
    }
}
