package task.service;

import exceptions.TaskNotFound;
import task.model.Task;

import java.util.List;

/**
 * The interface Task operations.
 */
public interface TaskOperations {
    /**
     * Add task task.
     *
     * @param task the task
     * @return the task
     */
    Task addTask(Task task);

    /**
     * Remove task task.
     *
     * @param id the id
     * @return the task
     */
    Task removeTask(int id) throws TaskNotFound;

    /**
     * Update task status task.
     *
     * @param id     the id
     * @param status the status
     * @return the task
     */
    Task updateTaskStatus(int id, String status) throws Exception;

    /**
     * Gets all tasks.
     *
     * @return the all tasks
     */
    List<Task> getAllTasks();

    /**
     * Search task by id task.
     *
     * @param id the id
     * @return the task
     */
    Task searchTaskById(int id) throws TaskNotFound;
}
