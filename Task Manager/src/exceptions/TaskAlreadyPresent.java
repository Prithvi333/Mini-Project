package exceptions;

/**
 * The type Task already present.
 */
public class TaskAlreadyPresent extends Exception {
    /**
     * Instantiates a new Task already present.
     *
     * @param message the message
     */
    public TaskAlreadyPresent(String message) {
        super(message);
    }
}
