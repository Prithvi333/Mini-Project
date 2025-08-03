package task.model;

import java.time.LocalDate;

/**
 * The type Work task.
 */
public class WorkTask extends Task {

    /**
     * Instantiates a new Work task.
     *
     * @param taskId      the task id
     * @param title       the title
     * @param description the description
     * @param status      the status
     * @param date        the date
     */
    public WorkTask(int taskId, String title, String description, String status, LocalDate date) {
        super(taskId, title, description, status, date);
    }

    @Override
    void displayTask() {
        System.out.println("------ Work Task Details ------");
        System.out.println("Task ID     : " + id);
        System.out.println("Title       : " + title);
        System.out.println("Description : " + description);
        System.out.println("Status      : " + status);
        System.out.println("Date        : " + dueDate);
        System.out.println("--------------------------------");
    }

}
