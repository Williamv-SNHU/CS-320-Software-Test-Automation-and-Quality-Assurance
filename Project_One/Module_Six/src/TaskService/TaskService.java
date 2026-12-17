package TaskService;
import java.util.HashMap;
import java.util.Map;

public class TaskService {
    // Tasks are stored in memory and indexed by their unique IDs.
    private final Map<String, Task> tasks = new HashMap<>();

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists.");
        }
        tasks.put(task.getTaskId(), task);
    }

    public void deleteTask(String taskId) {
        if (tasks.remove(taskId) == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
    }

    public void updateTaskName(String taskId, String name) {
        requireTask(taskId).setName(name);
    }

    public void updateTaskDescription(String taskId, String description) {
        requireTask(taskId).setDescription(description);
    }

    // Retrieve a task or reject an unknown ID.
    public Task getTask(String taskId) {
        return requireTask(taskId);
    }

    private Task requireTask(String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        return task;
    }
}