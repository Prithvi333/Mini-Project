package io;

import exceptions.TaskNotFound;
import task.model.PersonalTask;
import task.model.Task;
import task.model.WorkTask;
import task.service.TaskManager;
import task.service.TaskOperations;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * The type Input taker.
 */
public class InputTaker {
    private final Scanner scanner;
    private final TaskOperations taskOperations;

    /**
     * Instantiates a new Input taker.
     *
     * @param taskOperations the task operations
     */
    public InputTaker(TaskOperations taskOperations) {
        this.taskOperations = new TaskManager();
        scanner = new Scanner(System.in);
    }

    /**
     * Welcome screen.
     */
    public void welcomeScreen() {
        while (true) {
            System.out.println("\n===============================");
            System.out.println("      📝 TASK MANAGER APP      ");
            System.out.println("===============================");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Search Task by ID");
            System.out.println("4. Update Task Status");
            System.out.println("5. Remove Task");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTaskFlow();
                    break;
                case "2":
                    viewAllTasksFlow();
                    break;
                case "3":
                    searchTaskFlow();
                    break;
                case "4":
                    updateStatusFlow();
                    break;
                case "5":
                    removeTaskFlow();
                    break;
                case "6":
                    System.out.println("Exiting Task Manager. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }
    }

    private void addTaskFlow() {
        System.out.println("Choose Task Type: 1. Work  2. Personal");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Status (Pending/Completed): ");
        String status = scanner.nextLine();

        System.out.print("Enter Due Date (yyyy-mm-dd): ");
        String dateInput = scanner.nextLine();
        LocalDate dueDate = LocalDate.parse(dateInput);

        Task task;
        int taskId = generateTaskId();

        if (type == 1) {
            task = new WorkTask(taskId, title, description, status, dueDate);
        } else {
            task = new PersonalTask(taskId, title, description, status, dueDate);
        }

        taskOperations.addTask(task);
        System.out.println("✅ Task added successfully with task id " + taskId);


    }

    private void viewAllTasksFlow() {
        List<Task> tasks = taskOperations.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private void searchTaskFlow() {
        System.out.print("Enter Task ID to search: ");
        int id = Integer.parseInt(scanner.nextLine());
        try {
            Task taskOpt = taskOperations.searchTaskById(id);
            System.out.println(taskOpt);
        } catch (TaskNotFound ex) {
            System.out.println(ex.getMessage());
        }

    }

    private void updateStatusFlow() {
        System.out.print("Enter Task ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new Status (Pending/Completed): ");
        String status = scanner.nextLine();

        try {
            taskOperations.updateTaskStatus(id, status);
            System.out.println("✅ Task status updated.");
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void removeTaskFlow() {
        System.out.print("Enter Task ID to remove: ");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            taskOperations.removeTask(id);
            System.out.println("✅ Task removed.");
        } catch (TaskNotFound e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private int generateTaskId() {
        return (int) (Math.random() * 10000);
    }
}