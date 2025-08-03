package exceptions;

/**
 * The type Task not found.
 */
public class TaskNotFound extends Exception {
    /**
     * Instantiates a new Task not found.
     *
     * @param message the message
     */
    public TaskNotFound(String message) {
        super(message);
    }

    /**
     * Instantiates a new Task not found.
     *
     * @param id the id
     */
    public TaskNotFound(int id) {
        System.out.println("Task not found with id " + id);
    }

}
