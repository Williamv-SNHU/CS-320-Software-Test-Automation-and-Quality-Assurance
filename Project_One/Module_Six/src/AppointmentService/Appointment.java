package AppointmentService;
import java.util.Date;

public class Appointment {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_DESCRIPTION_LENGTH = 50;

    private final String appointmentId;
    private Date appointmentDate;
    private String description;

    // Constructor
    public Appointment(String appointmentId,
                       Date appointmentDate,
                       String description) {

        if (appointmentId == null || appointmentId.length() > MAX_ID_LENGTH) {
            throw new IllegalArgumentException("Invalid appointment ID");
        }

        this.appointmentId = appointmentId;
        setAppointmentDate(appointmentDate);
        setDescription(description);
    }

    // Return the appointment ID
    public String getAppointmentId() {
        return appointmentId;
    }

    // Return a copy of the appointment date
    public Date getAppointmentDate() {
        return new Date(appointmentDate.getTime());
    }

    // Return the appointment description
    public String getDescription() {
        return description;
    }

    // Update and validate the appointment date
    public void setAppointmentDate(Date appointmentDate) {

        if (appointmentDate == null ||
                appointmentDate.before(new Date())) {
            throw new IllegalArgumentException(
                    "Invalid appointment date");
        }

        this.appointmentDate = new Date(appointmentDate.getTime());
    }

    // Update and validate the appointment description
    public void setDescription(String description) {

        if (description == null || description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException(
                    "Invalid appointment description");
        }

        this.description = description;
    }
}