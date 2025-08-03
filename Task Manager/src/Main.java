import io.InputTaker;
import task.service.TaskManager;

public class Main {
    public static void main(String[] args) {
        new InputTaker(new TaskManager()).welcomeScreen();
    }
}