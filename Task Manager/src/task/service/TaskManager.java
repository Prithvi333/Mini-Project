package task.service;

import exceptions.InvalidTaskStatus;
import exceptions.TaskNotFound;
import task.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Task manager.
 */
public class TaskManager implements TaskOperations {
    /**
     * The Map.
     */
    Map<Integer, Task> map;

    @Override
    public Task addTask(Task task) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (!map.containsKey(task.getId())) {
            map.put(task.getId(), task);
        }
        return task;
    }

    @Override
    public Task removeTask(int id) throws TaskNotFound {
        if (!map.containsKey(id)) {
            throw new TaskNotFound(id);
        }
        Task task = map.get(id);
        map.remove(id);
        return task;


    }

    @Override
    public Task updateTaskStatus(int id, String status) throws Exception {
        if (!map.containsKey(id)) {
            throw new TaskNotFound(id);
        }
        if (!(status.equalsIgnoreCase("pending") || status.equalsIgnoreCase("completed"))) {
            throw new InvalidTaskStatus();
        }
        map.get(id).setStatus(status);
        return map.get(id);
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(map.values());
    }

    @Override
    public Task searchTaskById(int id) throws TaskNotFound {
        if (!map.containsKey(id)) {
            throw new TaskNotFound(id);
        }
        return map.get(id);
    }
}
