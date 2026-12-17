package TaskService;
public class Task {
    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 20;
    private static final int MAX_DESCRIPTION_LENGTH = 50;

    // The ID is assigned once and cannot be updated.
    private final String taskId;
    private String name;
    private String description;

    public Task(String taskId, String name, String description) {
        validateField(taskId, MAX_ID_LENGTH, "Task ID");
        validateField(name, MAX_NAME_LENGTH, "Name");
        validateField(description, MAX_DESCRIPTION_LENGTH, "Description");

        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

    // Use the same validation rules for construction and updates.
    private static void validateField(String value, int maxLength, String fieldName) {
        if (value == null || value.length() > maxLength) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be null or longer than " + maxLength + " characters.");
        }
    }

    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        validateField(name, MAX_NAME_LENGTH, "Name");
        this.name = name;
    }

    public void setDescription(String description) {
        validateField(description, MAX_DESCRIPTION_LENGTH, "Description");
        this.description = description;
    }
}