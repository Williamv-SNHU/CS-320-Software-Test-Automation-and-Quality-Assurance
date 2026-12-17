package AppointmentService;
import java.util.HashMap;
import java.util.Map;

public class AppointmentService {

    // In-memory storage for appointments
    private final Map<String, Appointment> appointments;

    // Constructor
    public AppointmentService() {
        appointments = new HashMap<>();
    }

    // Add an appointment with a unique ID
    public void addAppointment(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null");
        }

        String appointmentId = appointment.getAppointmentId();

        if (appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException(
                    "Appointment ID already exists");
        }

        appointments.put(appointmentId, appointment);
    }

    // Delete an appointment using its ID
    public void deleteAppointment(String appointmentId) {

        if (!appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException(
                    "Appointment ID not found");
        }

        appointments.remove(appointmentId);
    }

    // Retrieve an appointment or reject an unknown ID.
    public Appointment getAppointment(String appointmentId) {
        Appointment appointment = appointments.get(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment ID not found");
        }
        return appointment;
    }
}