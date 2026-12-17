package TaskService;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void testValidTask() {
        Task task = new Task("TASK001", "Study", "Complete module four");

        assertEquals("TASK001", task.getTaskId());
        assertEquals("Study", task.getName());
        assertEquals("Complete module four", task.getDescription());
    }

    @Test
    void testTaskIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(null, "Study", "Complete assignment"));
    }

    @Test
    void testTaskIdCannotExceedTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("12345678901", "Study", "Complete assignment"));
    }

    @Test
    void testNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", null, "Complete assignment"));
    }

    @Test
    void testNameCannotExceedTwentyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "123456789012345678901", "Description"));
    }

    @Test
    void testDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Study", null));
    }

    @Test
    void testDescriptionCannotExceedFiftyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Study", "123456789012345678901234567890123456789012345678901"));
    }

    @Test
    void testMaximumAllowedFieldLengths() {
        Task task = new Task("1234567890", "12345678901234567890", "12345678901234567890123456789012345678901234567890");

        assertEquals("1234567890", task.getTaskId());
        assertEquals("12345678901234567890", task.getName());
        assertEquals("12345678901234567890123456789012345678901234567890", task.getDescription());
    }

    @Test
    void testUpdateName() {
        Task task = new Task("1", "Original", "Description");
        task.setName("Updated");
        assertEquals("Updated", task.getName());
    }

    @Test
    void testUpdateDescription() {
        Task task = new Task("1", "Study", "Original");
        task.setDescription("Updated description");
        assertEquals("Updated description", task.getDescription());
    }

    @Test
    void testRejectNullNameUpdate() {
        Task task = new Task("1", "Original", "Description");
        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
        assertEquals("Original", task.getName());
    }

    @Test
    void testRejectNullDescriptionUpdate() {
        Task task = new Task("1", "Study", "Original");
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
        assertEquals("Original", task.getDescription());
    }

    @Test
    void testTaskIdDoesNotChangeWhenFieldsAreUpdated() {
        Task task = new Task("TASK001", "Original", "Original description");

        task.setName("Updated");
        task.setDescription("Updated description");

        assertEquals("TASK001", task.getTaskId());
    }

    @Test
    void testRejectOverlongNameUpdate() {
        Task task = new Task("1", "Original", "Description");
        assertThrows(IllegalArgumentException.class, () -> task.setName("X".repeat(21)));
        assertEquals("Original", task.getName());
    }

    @Test
    void testUpdateNameAtMaximum() {
        Task task = new Task("1", "Original", "Description");
        task.setName("X".repeat(20));
        assertEquals("X".repeat(20), task.getName());
    }

    @Test
    void testRejectOverlongDescriptionUpdate() {
        Task task = new Task("1", "Study", "Original");
        assertThrows(IllegalArgumentException.class, () -> task.setDescription("X".repeat(51)));
        assertEquals("Original", task.getDescription());
    }

    @Test
    void testUpdateDescriptionAtMaximum() {
        Task task = new Task("1", "Study", "Original");
        task.setDescription("X".repeat(50));
        assertEquals("X".repeat(50), task.getDescription());
    }
}