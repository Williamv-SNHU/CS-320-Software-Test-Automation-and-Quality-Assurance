package AppointmentService;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import org.junit.jupiter.api.Test;

class AppointmentTest {

    // One day in milliseconds
    private static final long ONE_DAY = 86400000L;

    // Generate a future date
    private Date futureDate() {
        return new Date(System.currentTimeMillis() + ONE_DAY);
    }

    // Generate a past date
    private Date pastDate() {
        return new Date(System.currentTimeMillis() - ONE_DAY);
    }

    // Test successful appointment creation
    @Test
    void testAppointmentCreation() {

        Date date = futureDate();

        Appointment appointment = new Appointment(
                "1234567890", date, "Doctor appointment");

        assertEquals("1234567890",
                appointment.getAppointmentId());

        assertEquals(date,
                appointment.getAppointmentDate());

        assertEquals("Doctor appointment",
                appointment.getDescription());
    }

    // Test an appointment ID longer than 10 characters
    @Test
    void testAppointmentIdTooLong() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(
                    "12345678901", futureDate(), "Appointment");
        });
    }

    // Test a null appointment ID
    @Test
    void testAppointmentIdNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(
                    null, futureDate(), "Appointment");
        });
    }

    // Test an appointment ID exactly 10 characters long
    @Test
    void testAppointmentIdMaximumLength() {

        Appointment appointment = new Appointment(
                "1234567890", futureDate(), "Appointment");

        assertEquals("1234567890",
                appointment.getAppointmentId());
    }

    // Test a null appointment date
    @Test
    void testAppointmentDateNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", null, "Appointment");
        });
    }

    // Test an appointment date in the past
    @Test
    void testAppointmentDateInPast() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(
                    "12345", pastDate(), "Appointment");
        });
    }

    // Test a null description
    @Test
    void testDescriptionNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", futureDate(), null);
        });
    }

    // Test a description longer than 50 characters
    @Test
    void testDescriptionTooLong() {

        String description =
                "123456789012345678901234567890123456789012345678901";

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(
                    "12345", futureDate(), description);
        });
    }

    // Test a description exactly 50 characters long
    @Test
    void testDescriptionMaximumLength() {

        String description =
                "12345678901234567890123456789012345678901234567890";

        Appointment appointment = new Appointment(
                "12345", futureDate(), description);

        assertEquals(description,
                appointment.getDescription());
    }

    // Test updating an appointment date
    @Test
    void testUpdateAppointmentDate() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        Date newDate = new Date(
                System.currentTimeMillis() + (2 * ONE_DAY));

        appointment.setAppointmentDate(newDate);

        assertEquals(newDate,
                appointment.getAppointmentDate());
        assertEquals("Appointment", appointment.getDescription());
    }

    // Test updating the date to null
    @Test
    void testUpdateAppointmentDateNull() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        Date original = appointment.getAppointmentDate();

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setAppointmentDate(null);
        });
        assertEquals(original, appointment.getAppointmentDate());
    }

    // Test updating the date to a past date
    @Test
    void testUpdateAppointmentDateInPast() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        Date original = appointment.getAppointmentDate();

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setAppointmentDate(pastDate());
        });
        assertEquals(original, appointment.getAppointmentDate());
    }

    // Test updating the appointment description
    @Test
    void testUpdateDescription() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Original description");

        Date originalDate = appointment.getAppointmentDate();
        appointment.setDescription("Updated description");

        assertEquals("Updated description",
                appointment.getDescription());
        assertEquals(originalDate, appointment.getAppointmentDate());
    }

    // Test updating the description to null
    @Test
    void testUpdateDescriptionNull() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        String original = appointment.getDescription();

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setDescription(null);
        });
        assertEquals(original, appointment.getDescription());
    }

    // Test updating the description beyond 50 characters
    @Test
    void testUpdateDescriptionTooLong() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        String description =
                "123456789012345678901234567890123456789012345678901";

        String original = appointment.getDescription();

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setDescription(description);
        });
        assertEquals(original, appointment.getDescription());
    }

    // Verify the appointment ID remains unchanged
    @Test
    void testAppointmentIdUnchanged() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        appointment.setDescription("Updated appointment");
        appointment.setAppointmentDate(futureDate());

        assertEquals("12345",
                appointment.getAppointmentId());
    }

    // Verify the original date cannot modify the stored date
    @Test
    void testOriginalDateProtection() {

        Date date = futureDate();
        long originalTime = date.getTime();

        Appointment appointment = new Appointment(
                "12345", date, "Appointment");

        date.setTime(0);

        assertEquals(originalTime,
                appointment.getAppointmentDate().getTime());
    }

    // Verify the returned date cannot modify the stored date
    @Test
    void testReturnedDateProtection() {

        Date date = futureDate();

        Appointment appointment = new Appointment(
                "12345", date, "Appointment");

        Date returnedDate = appointment.getAppointmentDate();
        returnedDate.setTime(0);

        assertEquals(date,
                appointment.getAppointmentDate());
    }

    // Test a description update at the exact 50-character limit.
    @Test
    void testUpdateDescriptionMaximumLength() {
        Appointment appointment = new Appointment("12345", futureDate(), "Appointment");
        String description = "D".repeat(50);
        Date originalDate = appointment.getAppointmentDate();
        appointment.setDescription(description);
        assertEquals(description, appointment.getDescription());
        assertEquals(originalDate, appointment.getAppointmentDate());
    }

    // Verify that a date supplied to the setter cannot change the stored date.
    @Test
    void testUpdatedDateProtection() {
        Appointment appointment = new Appointment("12345", futureDate(), "Appointment");
        Date newDate = new Date(System.currentTimeMillis() + 2 * ONE_DAY);
        long expectedTime = newDate.getTime();
        appointment.setAppointmentDate(newDate);
        newDate.setTime(0);
        assertEquals(expectedTime, appointment.getAppointmentDate().getTime());
    }
}