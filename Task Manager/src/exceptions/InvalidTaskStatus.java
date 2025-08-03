package exceptions;

/**
 * The type Invalid task status.
 */
public class InvalidTaskStatus extends Exception {
    /**
     * Instantiates a new Invalid task status.
     */
    public InvalidTaskStatus() {
        System.out.println("Invalid task status");
    }

    /**
     * Instantiates a new Invalid task status.
     *
     * @param message the message
     */
    public InvalidTaskStatus(String message) {
        super(message);
    }
}
