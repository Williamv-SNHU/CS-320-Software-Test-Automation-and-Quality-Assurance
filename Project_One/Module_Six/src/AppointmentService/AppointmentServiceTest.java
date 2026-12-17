package AppointmentService;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AppointmentServiceTest {

    private AppointmentService service;

    // Create a new service before each test
    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

    // Generate a future appointment date
    private Date futureDate() {
        return new Date(
                System.currentTimeMillis() + 86400000L);
    }

    // Test adding an appointment
    @Test
    void testAddAppointment() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        service.addAppointment(appointment);

        assertNotNull(service.getAppointment("12345"));

        assertEquals(appointment,
                service.getAppointment("12345"));
    }

    // Test adding multiple unique appointments
    @Test
    void testAddMultipleAppointments() {

        Appointment first = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        Appointment second = new Appointment(
                "67890", futureDate(), "Dentist appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        assertEquals(first,
                service.getAppointment("12345"));

        assertEquals(second,
                service.getAppointment("67890"));
    }

    // Test adding a duplicate appointment ID
    @Test
    void testAddDuplicateAppointment() {

        Appointment first = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        Appointment duplicate = new Appointment(
                "12345", futureDate(), "Dentist appointment");

        service.addAppointment(first);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(duplicate);
        });

        // Verify the original appointment was not replaced
        assertEquals(first,
                service.getAppointment("12345"));
    }

    // Test adding a null appointment
    @Test
    void testAddNullAppointment() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(null);
        });
    }

    // Test deleting an appointment
    @Test
    void testDeleteAppointment() {

        Appointment appointment = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        service.addAppointment(appointment);
        service.deleteAppointment("12345");

        assertThrows(IllegalArgumentException.class,
                () -> service.getAppointment("12345"));
    }

    // Test deleting an appointment that does not exist
    @Test
    void testDeleteNonexistentAppointment() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("99999");
        });
    }

    // Test deleting only the requested appointment
    @Test
    void testDeleteCorrectAppointment() {

        Appointment first = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        Appointment second = new Appointment(
                "67890", futureDate(), "Dentist appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        service.deleteAppointment("12345");

        assertThrows(IllegalArgumentException.class,
                () -> service.getAppointment("12345"));

        assertEquals(second,
                service.getAppointment("67890"));
    }

    // Test retrieving a nonexistent appointment
    @Test
    void testGetNonexistentAppointment() {

        assertThrows(IllegalArgumentException.class,
                () -> service.getAppointment("99999"));
    }

    // Test reusing an ID after deleting an appointment
    @Test
    void testAddAppointmentAfterDeletion() {

        Appointment first = new Appointment(
                "12345", futureDate(), "Original appointment");

        service.addAppointment(first);
        service.deleteAppointment("12345");

        Appointment second = new Appointment(
                "12345", futureDate(), "New appointment");

        service.addAppointment(second);

        assertEquals(second,
                service.getAppointment("12345"));
    }
}