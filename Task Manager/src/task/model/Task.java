package task.model;

import java.time.LocalDate;

/**
 * The type Task.
 */
abstract public class Task {
    int id;
    String title;
    String description;
    String status;
    LocalDate dueDate;

    /**
     * Instantiates a new Task.
     *
     * @param id          the id
     * @param title       the title
     * @param description the description
     * @param status      the status
     * @param dueDate     the due date
     */
    public Task(int id, String title, String description, String status, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", dueDate=" + dueDate +
                '}';
    }

    /**
     * Display task.
     */
    abstract void displayTask();

}
