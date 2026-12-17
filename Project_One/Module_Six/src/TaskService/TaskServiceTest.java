package TaskService;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void testAddTask() {
        Task task = new Task("1", "Study", "Complete assignment");
        taskService.addTask(task);

        assertSame(task, taskService.getTask("1"));
    }

    @Test
    void testAddMultipleTasksWithDifferentIds() {
        taskService.addTask(new Task("1", "Study", "Read chapter"));
        taskService.addTask(new Task("2", "Exercise", "Go for a walk"));

        assertEquals("Study", taskService.getTask("1").getName());
        assertEquals("Exercise", taskService.getTask("2").getName());
    }

    @Test
    void testDuplicateTaskIdIsRejected() {
        taskService.addTask(new Task("1", "First", "First task"));

        assertThrows(IllegalArgumentException.class,
                () -> taskService.addTask(new Task("1", "Second", "Second task")));
        assertEquals("First", taskService.getTask("1").getName());
        assertEquals("First task", taskService.getTask("1").getDescription());
    }

    @Test
    void testCannotAddNullTask() {
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(null));
    }

    @Test
    void testDeleteTask() {
        taskService.addTask(new Task("1", "Study", "Complete assignment"));
        taskService.deleteTask("1");

        assertThrows(IllegalArgumentException.class, () -> taskService.getTask("1"));
    }

    @Test
    void testDeleteNonexistentTaskIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> taskService.deleteTask("missing"));
    }

    @Test
    void testUpdateTaskName() {
        taskService.addTask(new Task("1", "Original", "Description"));
        taskService.updateTaskName("1", "Updated");

        assertEquals("Updated", taskService.getTask("1").getName());
    }

    @Test
    void testUpdateTaskDescription() {
        taskService.addTask(new Task("1", "Study", "Original"));
        taskService.updateTaskDescription("1", "Updated description");

        assertEquals("Updated description", taskService.getTask("1").getDescription());
    }

    @Test
    void testUpdatesDoNotChangeTaskId() {
        taskService.addTask(new Task("1", "Original", "Original description"));
        taskService.updateTaskName("1", "Updated");
        taskService.updateTaskDescription("1", "Updated description");

        assertEquals("1", taskService.getTask("1").getTaskId());
    }

    @Test
    void testUpdateNameForNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskName("missing", "Updated"));
    }

    @Test
    void testRejectNullNameUpdate() {
        taskService.addTask(new Task("1", "Original", "Description"));
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskName("1", null));
        assertEquals("Original", taskService.getTask("1").getName());
    }

    @Test
    void testRejectNullDescriptionUpdate() {
        taskService.addTask(new Task("1", "Study", "Original"));
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskDescription("1", null));
        assertEquals("Original", taskService.getTask("1").getDescription());
    }

    @Test
    void testUpdateDescriptionForNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskDescription("missing", "Updated"));
    }

    @Test
    void testGetNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () -> taskService.getTask("missing"));
    }

    @Test
    void testDeletingOneTaskPreservesOtherTasks() {
        taskService.addTask(new Task("1", "Study", "Read chapter"));
        Task second = new Task("2", "Exercise", "Go for a walk");
        taskService.addTask(second);
        taskService.deleteTask("1");
        assertThrows(IllegalArgumentException.class, () -> taskService.getTask("1"));
        assertSame(second, taskService.getTask("2"));
        assertEquals("Exercise", taskService.getTask("2").getName());
        assertEquals("Go for a walk", taskService.getTask("2").getDescription());
    }

    @Test
    void testAddTaskAtMaximumFieldLengths() {
        Task task = new Task("1234567890", "N".repeat(20), "D".repeat(50));
        taskService.addTask(task);
        Task stored = taskService.getTask("1234567890");
        assertEquals("1234567890", stored.getTaskId());
        assertEquals("N".repeat(20), stored.getName());
        assertEquals("D".repeat(50), stored.getDescription());
    }

    @Test
    void testRejectOverlongNameUpdate() {
        taskService.addTask(new Task("1", "Original", "Description"));
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskName("1", "X".repeat(21)));
        assertEquals("Original", taskService.getTask("1").getName());
    }

    @Test
    void testUpdateNameAtMaximum() {
        taskService.addTask(new Task("1", "Original", "Description"));
        taskService.updateTaskName("1", "X".repeat(20));
        assertEquals("X".repeat(20), taskService.getTask("1").getName());
    }

    @Test
    void testRejectOverlongDescriptionUpdate() {
        taskService.addTask(new Task("1", "Study", "Original"));
        assertThrows(IllegalArgumentException.class, () -> taskService.updateTaskDescription("1", "X".repeat(51)));
        assertEquals("Original", taskService.getTask("1").getDescription());
    }

    @Test
    void testUpdateDescriptionAtMaximum() {
        taskService.addTask(new Task("1", "Study", "Original"));
        taskService.updateTaskDescription("1", "X".repeat(50));
        assertEquals("X".repeat(50), taskService.getTask("1").getDescription());
    }
}